package com.spring_design_patterns.app;

import com.spring_design_patterns.buttons.Button;
import com.spring_design_patterns.checkboxes.Checkbox;
import com.spring_design_patterns.factories.GUIFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factoty) {
        button = factoty.createButton();
        checkbox = factoty.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);


    }

}
