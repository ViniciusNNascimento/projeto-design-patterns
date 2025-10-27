package com.spring_design_patterns.buttons;


public class MacOsButton implements Button {
    @Override
    public void paint() {
        System.out.println("Voce criou um button MacOsButton.");
    }
}
