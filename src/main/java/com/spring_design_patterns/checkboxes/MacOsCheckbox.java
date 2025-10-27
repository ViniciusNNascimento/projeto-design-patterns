package com.spring_design_patterns.checkboxes;


import com.spring_design_patterns.buttons.Button;

public class MacOsCheckbox implements Checkbox {
    @Override
    public void paint() {
        System.out.println("Voce criou um button MacOsCheckbox.");
    }
}
