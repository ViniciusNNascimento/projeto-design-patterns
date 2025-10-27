package com.spring_design_patterns.checkboxes;


import com.spring_design_patterns.buttons.Button;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("You have created WindowsCheckbox.");
    }
}
