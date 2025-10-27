package com.spring_design_patterns;

import com.spring_design_patterns.app.Application;
import com.spring_design_patterns.factories.GUIFactory;
import com.spring_design_patterns.factories.MacOsFactory;
import com.spring_design_patterns.factories.WindowsFactory;

public class Demo {
    private static Application configureApplication(){
        Application app;
        GUIFactory factory;
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("mac")) {
            factory =  new MacOsFactory();
        } else {
            factory = new WindowsFactory();
        }

        app = new Application(factory);
        return app;

    }
    public static void main(String[] args) {
        Application app = configureApplication();
        app.paint();
    }

}
