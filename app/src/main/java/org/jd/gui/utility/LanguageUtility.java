package org.jd.gui.utility;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.awt.event.AWTEventListener;
import java.awt.event.WindowEvent;
import java.util.concurrent.atomic.AtomicBoolean;

public final class LanguageUtility {
    protected static final String ORIGINAL_TEXT = "org.jd.gui.originalText";
    protected static final Map<String, String> CHINESE = new HashMap<>();
    protected static volatile String language = "en";
    protected static final AtomicBoolean listenerInstalled = new AtomicBoolean();

    static {
        CHINESE.put("Java Decompiler", "Java 反编译器");
        CHINESE.put("File", "文件"); CHINESE.put("Edit", "编辑"); CHINESE.put("Navigation", "导航"); CHINESE.put("Search", "搜索"); CHINESE.put("Help", "帮助");
        CHINESE.put("Open File...", "打开文件..."); CHINESE.put("Close", "关闭"); CHINESE.put("Save", "保存"); CHINESE.put("Save All Sources", "保存所有源代码");
        CHINESE.put("Exit", "退出"); CHINESE.put("Copy", "复制"); CHINESE.put("Paste Log", "粘贴日志"); CHINESE.put("Select all", "全选");
        CHINESE.put("Find...", "查找..."); CHINESE.put("Open Type...", "打开类型..."); CHINESE.put("Open Type Hierarchy...", "打开类型层次结构..."); CHINESE.put("Go to Line...", "转到行...");
        CHINESE.put("Back", "后退"); CHINESE.put("Forward", "前进"); CHINESE.put("JD Web site", "JD 网站"); CHINESE.put("JD-GUI issues", "JD-GUI 问题反馈"); CHINESE.put("JD-Core issues", "JD-Core 问题反馈");
        CHINESE.put("Preferences...", "偏好设置..."); CHINESE.put("About...", "关于..."); CHINESE.put("Recent Files", "最近的文件"); CHINESE.put("Find: ", "查找："); CHINESE.put("Next", "下一个"); CHINESE.put("Previous", "上一个"); CHINESE.put("Case sensitive", "区分大小写");
        CHINESE.put("Preferences", "偏好设置"); CHINESE.put("Ok", "确定"); CHINESE.put("Cancel", "取消"); CHINESE.put("About Java Decompiler", "关于 Java 反编译器"); CHINESE.put("Open Type", "打开类型"); CHINESE.put("Hierarchy Type", "类型层次结构"); CHINESE.put("Go to Line", "转到行");
        CHINESE.put("Copyright © 2008, 2019 Emmanuel Dupuy", "版权所有 © 2008、2019 Emmanuel Dupuy");
        CHINESE.put("Select a type to open (* = any string, ? = any character, TZ = TimeZone):", "选择要打开的类型（* = 任意字符串，? = 任意字符，TZ = 时区）：");
        CHINESE.put("Matching types:", "匹配的类型："); CHINESE.put("Open", "打开"); CHINESE.put("Search", "搜索"); CHINESE.put("Search string (* = any string, ? = any character):", "搜索字符串（* = 任意字符串，? = 任意字符）：");
        CHINESE.put("Search For", "搜索内容"); CHINESE.put("Limit To", "限制范围"); CHINESE.put("Enter line number (1..xxx):", "输入行号（1..xxx）：");
        CHINESE.put("All files", "所有文件"); CHINESE.put("Invalid input fileloader", "无效的输入文件加载器");
        CHINESE.put("Type", "类型"); CHINESE.put("Field", "字段"); CHINESE.put("Constructor", "构造方法"); CHINESE.put("Method", "方法"); CHINESE.put("String Constant", "字符串常量"); CHINESE.put("Java Module", "Java 模块"); CHINESE.put("Declarations", "声明"); CHINESE.put("References", "引用"); CHINESE.put("Matching entries:", "匹配的条目：");
        CHINESE.put("No files are open", "没有打开的文件"); CHINESE.put("Open a file with menu \"File > Open File...\"", "使用“文件 > 打开文件...”菜单打开文件"); CHINESE.put("Open recent files with menu \"File > Recent Files\"", "使用“文件 > 最近的文件”菜单打开最近文件"); CHINESE.put("Explorer", "浏览器"); CHINESE.put("Drag and drop files from Explorer", "从资源管理器拖放文件"); CHINESE.put("Drag and drop files from the Finder", "从 Finder 拖放文件"); CHINESE.put("Drag and drop files from your file manager", "从文件管理器拖放文件");
        CHINESE.put("Save All Sources", "保存所有源代码"); CHINESE.put("Error", "错误"); CHINESE.put("Are you sure?", "确定吗？"); CHINESE.put("File not found", "找不到文件");
        CHINESE.put("User Interface", "用户界面"); CHINESE.put("Main window", "主窗口"); CHINESE.put("Tabs", "标签页"); CHINESE.put("Tabs on a single line", "标签页显示在单行"); CHINESE.put("Single instance", "单实例");
        CHINESE.put("Viewer", "查看器"); CHINESE.put("Appearance", "外观"); CHINESE.put("Font size", "字体大小"); CHINESE.put("Decompiler", "反编译器"); CHINESE.put("Class file", "类文件"); CHINESE.put("Escape unicode characters", "转义 Unicode 字符"); CHINESE.put("Realign line numbers", "重新对齐行号");
        CHINESE.put("Source Saver", "源代码保存"); CHINESE.put("Write original line numbers", "写入原始行号"); CHINESE.put("Write metadata", "写入元数据"); CHINESE.put("Source loader", "源代码加载"); CHINESE.put("Search source code on maven.org for:", "在 maven.org 搜索源代码："); CHINESE.put("Reset", "重置");
        CHINESE.put("Indexer", "索引器"); CHINESE.put("Directory exploration", "目录遍历"); CHINESE.put("Maximum depth", "最大深度"); CHINESE.put("Language:", "语言："); CHINESE.put("Theme:", "主题："); CHINESE.put("Display", "显示"); CHINESE.put("中文", "中文");
        CHINESE.put("Close Others", "关闭其他"); CHINESE.put("Close All", "全部关闭"); CHINESE.put("Select Tab", "选择标签页"); CHINESE.put("Close this panel", "关闭此面板");
        CHINESE.put("Save All Sources action failed.", "保存所有源代码失败。"); CHINESE.put("Saving", "正在保存"); CHINESE.put("Line number out of range", "行号超出范围"); CHINESE.put("Line number not found", "找不到该行号"); CHINESE.put("Not a number", "不是有效数字"); CHINESE.put("Open a file", "打开文件"); CHINESE.put("Quit this program", "退出程序"); CHINESE.put("Open JD Web site", "打开 JD 网站"); CHINESE.put("Open JD-GUI issues page", "打开 JD-GUI 问题反馈页面"); CHINESE.put("Open JD-Core issues page", "打开 JD-Core 问题反馈页面"); CHINESE.put("Open the preferences panel", "打开偏好设置"); CHINESE.put("About JD-GUI", "关于 JD-GUI");
    }

    public static void apply(Component component, String language) {
        configure(language);
        applyComponent(component, "zh_CN".equals(language));
    }

    public static void setLanguage(String language) {
        configure(language);
        for (Window window : Window.getWindows()) {
            applyComponent(window, "zh_CN".equals(language));
        }
    }

    protected static void configure(String language) {
        LanguageUtility.language = language;
        JComponent.setDefaultLocale("zh_CN".equals(language) ? Locale.SIMPLIFIED_CHINESE : Locale.ENGLISH);
        if (listenerInstalled.compareAndSet(false, true)) {
            Toolkit.getDefaultToolkit().addAWTEventListener(event -> {
                if (event instanceof WindowEvent && event.getID() == WindowEvent.WINDOW_OPENED) {
                    apply((Window)event.getSource(), LanguageUtility.language);
                }
            }, AWTEvent.WINDOW_EVENT_MASK);
        }
    }

    protected static void applyComponent(Component component, boolean chinese) {
        if (component instanceof Window) {
            Window window = (Window)component;
            if (window instanceof Frame) {
                Frame frame = (Frame)window;
                frame.setTitle(text(frame, frame.getTitle(), chinese));
            } else if (window instanceof Dialog) {
                Dialog dialog = (Dialog)window;
                dialog.setTitle(text(dialog, dialog.getTitle(), chinese));
            }
        }
        if (component instanceof AbstractButton) {
            AbstractButton button = (AbstractButton)component;
            button.setText(text(button, button.getText(), chinese, "text"));
            button.setToolTipText(text(button, button.getToolTipText(), chinese, "tooltip"));
            Action action = button.getAction();
            if (action != null && action.getValue(Action.NAME) instanceof String) {
                action.putValue(Action.NAME, translated((String)action.getValue(Action.NAME), chinese));
            }
        } else if (component instanceof JLabel) {
            JLabel label = (JLabel)component;
            label.setText(text(label, label.getText(), chinese, "text"));
        }
        if (component instanceof JComponent) {
            JComponent jComponent = (JComponent)component;
            if (jComponent.getBorder() instanceof TitledBorder) {
                TitledBorder border = (TitledBorder)jComponent.getBorder();
                border.setTitle(text(jComponent, border.getTitle(), chinese, "border"));
            }
            jComponent.setToolTipText(text(jComponent, jComponent.getToolTipText(), chinese, "tooltip"));
        }
        if (component instanceof Container) {
            for (Component child : ((Container)component).getComponents()) {
                applyComponent(child, chinese);
            }
        }
    }

    protected static String text(JComponent component, String current, boolean chinese, String type) {
        if (current == null) return null;
        String key = ORIGINAL_TEXT + type;
        String original = (String)component.getClientProperty(key);
        if (original == null) {
            original = current;
            component.putClientProperty(key, original);
        }
        return translated(original, chinese);
    }

    protected static String text(Window window, String current, boolean chinese) {
        if (current == null) return null;
        String original = (String)window.getName();
        if (original == null || !original.startsWith(ORIGINAL_TEXT)) {
            original = ORIGINAL_TEXT + current;
            window.setName(original);
        }
        return translated(original.substring(ORIGINAL_TEXT.length()), chinese);
    }

    protected static String translated(String original, boolean chinese) {
        if (!chinese) return original;
        String result = CHINESE.get(original);
        if (result != null) return result;
        int separator = original.indexOf(" - Java Decompiler");
        if (separator >= 0) return original.substring(0, separator) + " - " + CHINESE.get("Java Decompiler");
        int matchingTypes = original.indexOf(" matching types:");
        if (matchingTypes > 0) return original.substring(0, matchingTypes) + " 个匹配的类型：";
        if (original.startsWith("1 matching type:")) return "1 个匹配的类型：";
        int matchingEntries = original.indexOf(" matching entries:");
        if (matchingEntries > 0) return original.substring(0, matchingEntries) + " 个匹配的条目：";
        if (original.startsWith("1 matching entry:")) return "1 个匹配的条目：";
        if (original.startsWith("Maximum depth")) return original.replace("Maximum depth", "最大深度");
        if (original.startsWith("Font size")) return original.replace("Font size", "字体大小");
        if (original.startsWith("Enter line number (1..")) return original.replace("Enter line number", "输入行号").replace(":", "：");
        if (original.startsWith("version ")) return original.replace("version ", "版本 ");
        if (original.startsWith("Saving '")) return original.replace("Saving '", "正在保存“").replace("'...", "”...");
        if (original.endsWith(" locations:")) return original.substring(0, original.length() - " locations:".length()) + " 个位置：";
        if (original.startsWith("All files (")) return original.replace("All files", "所有文件");
        if (original.startsWith("File not found: ")) return original.replace("File not found:", "找不到文件：");
        if (original.startsWith("Invalid input fileloader: ")) return original.replace("Invalid input fileloader:", "无效的输入文件加载器：");
        int start = 0;
        int end = original.length();
        while (start < end && Character.isWhitespace(original.charAt(start))) start++;
        while (end > start && Character.isWhitespace(original.charAt(end - 1))) end--;
        String trimmed = original.substring(start, end);
        return original.substring(0, start) + CHINESE.getOrDefault(trimmed, trimmed) + original.substring(end);
    }

    public static String translate(String text) {
        return translated(text, "zh_CN".equals(language));
    }
}
