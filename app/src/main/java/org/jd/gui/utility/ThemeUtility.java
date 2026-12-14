package org.jd.gui.utility;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.sun.jna.platform.win32.Advapi32;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.platform.win32.WinReg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.AWTEventListener;
import java.awt.event.ContainerEvent;
import java.awt.event.WindowEvent;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ThemeUtility {
    protected static final String WINDOWS_THEME_KEY = "Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize";
    protected static volatile String theme = "Light";
    protected static volatile boolean darkTheme;
    protected static final AtomicBoolean watcherStarted = new AtomicBoolean();
    protected static final AtomicBoolean componentListenerStarted = new AtomicBoolean();

    public static void apply(String selectedTheme) {
        theme = selectedTheme;
        if (componentListenerStarted.compareAndSet(false, true)) {
            Toolkit.getDefaultToolkit().addAWTEventListener(event -> {
                if (event instanceof WindowEvent && event.getID() == WindowEvent.WINDOW_OPENED) {
                    applyEditorColors((Window)event.getSource(), darkTheme);
                } else if (event instanceof ContainerEvent && event.getID() == ContainerEvent.COMPONENT_ADDED) {
                    Component child = ((ContainerEvent)event).getChild();
                    if (child instanceof JTextArea) {
                        applyEditorColors(child, darkTheme);
                    }
                }
            }, AWTEvent.WINDOW_EVENT_MASK | AWTEvent.CONTAINER_EVENT_MASK);
        }
        if ("System".equals(selectedTheme) && isWindows()) {
            startWindowsThemeWatcher();
        }
        applyLookAndFeel(resolveDark(selectedTheme));
    }

    protected static boolean resolveDark(String selectedTheme) {
        if ("Dark".equals(selectedTheme)) {
            return true;
        }
        if ("System".equals(selectedTheme) && isWindows()) {
            try {
                return Advapi32Util.registryGetIntValue(WinReg.HKEY_CURRENT_USER, WINDOWS_THEME_KEY, "AppsUseLightTheme") == 0;
            } catch (RuntimeException e) {
                return false;
            }
        }
        return false;
    }

    protected static void applyLookAndFeel(boolean dark) {
        try {
            darkTheme = dark;
            UIManager.setLookAndFeel(dark ? new FlatDarkLaf() : new FlatLightLaf());
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
                applyEditorColors(window, dark);
                window.repaint();
            }
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    protected static void applyEditorColors(Component component, boolean dark) {
        if (component instanceof JTextArea) {
            JTextArea textArea = (JTextArea)component;
            textArea.setBackground(dark ? new Color(0x282A36) : Color.WHITE);
            textArea.setForeground(dark ? new Color(0xF8F8F2) : Color.BLACK);
            textArea.setCaretColor(dark ? new Color(0xF8F8F2) : Color.BLACK);
            textArea.setSelectionColor(dark ? new Color(0x44475A) : new Color(0xB5D5FF));
        }
        if (component instanceof Container) {
            for (Component child : ((Container)component).getComponents()) {
                applyEditorColors(child, dark);
            }
        }
    }

    protected static void startWindowsThemeWatcher() {
        if (!watcherStarted.compareAndSet(false, true)) {
            return;
        }
        Thread watcher = new Thread(() -> {
            WinReg.HKEYByReference key = new WinReg.HKEYByReference();
            int result = Advapi32.INSTANCE.RegOpenKeyEx(WinReg.HKEY_CURRENT_USER, WINDOWS_THEME_KEY, 0, WinNT.KEY_NOTIFY, key);
            if (result != 0) {
                return;
            }
            try {
                while (true) {
                    result = Advapi32.INSTANCE.RegNotifyChangeKeyValue(key.getValue(), false, WinNT.REG_NOTIFY_CHANGE_LAST_SET, null, false);
                    if (result != 0) {
                        return;
                    }
                    SwingUtilities.invokeLater(() -> {
                        if ("System".equals(theme)) {
                            applyLookAndFeel(resolveDark(theme));
                        }
                    });
                }
            } finally {
                Advapi32.INSTANCE.RegCloseKey(key.getValue());
            }
        }, "Windows theme listener");
        watcher.setDaemon(true);
        watcher.start();
    }

    protected static boolean isWindows() {
        return System.getProperty("os.name", "").startsWith("Windows");
    }
}
