package org.jd.gui.utility;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.sun.jna.platform.win32.Advapi32;
import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.platform.win32.WinReg;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ThemeUtility {
    protected static final String WINDOWS_THEME_KEY = "Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize";
    protected static volatile String theme = "Light";
    protected static volatile boolean darkTheme;
    protected static final AtomicBoolean watcherStarted = new AtomicBoolean();

    public static void apply(String selectedTheme) {
        theme = selectedTheme;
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
            UIManager.setLookAndFeel(dark ? new FlatDarkLaf() : new FlatLightLaf());
            darkTheme = dark;
            UIManager.put("JDGUI.darkTheme", Boolean.valueOf(dark));
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
                updateControlColors(window);
                window.repaint();
            }
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    protected static void updateControlColors(Component component) {
        if (component instanceof JTextField) {
            component.setBackground(UIManager.getColor("TextField.background"));
            Color foreground = UIManager.getColor(component.isEnabled() ? "TextField.foreground" : "TextField.disabledForeground");
            if (foreground != null) component.setForeground(foreground);
        } else if (component instanceof JTextArea && !component.getClass().getName().startsWith("org.fife.")) {
            component.setBackground(UIManager.getColor("TextArea.background"));
            Color foreground = UIManager.getColor(component.isEnabled() ? "TextArea.foreground" : "TextArea.disabledForeground");
            if (foreground != null) component.setForeground(foreground);
        }
        if (component instanceof JComponent) {
            JComponent jComponent = (JComponent)component;
            if (jComponent.getBorder() instanceof TitledBorder) {
                ((TitledBorder)jComponent.getBorder()).setTitleColor(UIManager.getColor("Label.foreground"));
            }
        }
        if (component instanceof Container) {
            for (Component child : ((Container)component).getComponents()) {
                updateControlColors(child);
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
