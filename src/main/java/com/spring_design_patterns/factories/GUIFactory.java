package com.spring_design_patterns.factories;

import com.spring_design_patterns.buttons.Button;
import com.spring_design_patterns.checkboxes.Checkbox;

public interface GUIFactory  {

    Button createButton();
    Checkbox createCheckbox();


}
