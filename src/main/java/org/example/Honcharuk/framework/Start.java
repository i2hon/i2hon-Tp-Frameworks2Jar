package org.example.Honcharuk.framework;

public class Start {
    private Framework framework;

    public Start(String pathConfig) {
        framework = new Framework(pathConfig);
    }

    public void init() {
        framework.ejecutar();
    }
}