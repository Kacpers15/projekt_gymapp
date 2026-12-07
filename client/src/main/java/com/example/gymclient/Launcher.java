package com.example.gymclient;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Launcher {

    private static final Logger JAVAFX_STARTUP_LOGGER = Logger.getLogger("com.sun.javafx.application.PlatformImpl");

    public static void main(String[] args) {

        JAVAFX_STARTUP_LOGGER.setLevel(Level.SEVERE);
        GymClientApp.main(args);
    }
}
