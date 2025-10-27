package com.spring_design_patterns.factories;

import com.spring_design_patterns.buttons.Button;
import com.spring_design_patterns.buttons.WindowsButton;
import com.spring_design_patterns.checkboxes.Checkbox;
import com.spring_design_patterns.checkboxes.WindowsCheckbox;

public class WindowsFactory implements GUIFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
