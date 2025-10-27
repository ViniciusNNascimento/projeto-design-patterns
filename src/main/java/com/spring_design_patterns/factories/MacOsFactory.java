package com.spring_design_patterns.factories;

import com.spring_design_patterns.buttons.Button;
import com.spring_design_patterns.buttons.MacOsButton;
import com.spring_design_patterns.checkboxes.Checkbox;
import com.spring_design_patterns.checkboxes.MacOsCheckbox;

public class MacOsFactory implements GUIFactory{
    @Override
    public Button createButton() {
        return new MacOsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacOsCheckbox();
    }
}
