package org.jd.gui.service.preferencespanel;

import org.jd.gui.spi.PreferencesPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class DisplayPreferencesProvider extends JPanel implements PreferencesPanel {
    protected static final String LANGUAGE_KEY = "DisplayPreferences.language";
    protected static final String THEME_KEY = "DisplayPreferences.theme";
    protected final JComboBox<String> languageComboBox = new JComboBox<>(new String[] {"English", "中文"});
    protected final JComboBox<String> themeComboBox = new JComboBox<>(new String[] {"Light", "Dark", "System"});

    public DisplayPreferencesProvider() {
        super(new GridLayout(2, 2, 8, 6));
        add(new JLabel("Language:"));
        add(languageComboBox);
        add(new JLabel("Theme:"));
        add(themeComboBox);
    }

    @Override public String getPreferencesGroupTitle() { return "User Interface"; }
    @Override public String getPreferencesPanelTitle() { return "Display"; }
    @Override public boolean isActivated() { return true; }
    @Override public void init(Color errorBackgroundColor) {}
    @Override public JComponent getPanel() { return this; }
    @Override public void loadPreferences(Map<String, String> preferences) {
        languageComboBox.setSelectedItem("zh_CN".equals(preferences.get(LANGUAGE_KEY)) ? "中文" : "English");
        String theme = preferences.get(THEME_KEY);
        themeComboBox.setSelectedItem(("Dark".equals(theme) || "System".equals(theme)) ? theme : "Light");
    }
    @Override public void savePreferences(Map<String, String> preferences) {
        preferences.put(LANGUAGE_KEY, "中文".equals(languageComboBox.getSelectedItem()) ? "zh_CN" : "en");
        preferences.put(THEME_KEY, (String)themeComboBox.getSelectedItem());
    }
    @Override public boolean arePreferencesValid() { return true; }
    @Override public void addPreferencesChangeListener(PreferencesPanelChangeListener listener) {}
}
