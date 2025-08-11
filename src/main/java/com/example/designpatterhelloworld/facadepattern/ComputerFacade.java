package com.example.designpatterhelloworld.facadepattern;

// Facade
public class ComputerFacade {
    private final PowerSupply power;
    private final OSLoader loader;
    private final Kernel kernel;
    private final DriverManager driverManager;

    public ComputerFacade() {
        this.power = new PowerSupply();
        this.loader = new OSLoader();
        this.kernel = new Kernel();
        this.driverManager = new DriverManager();
    }

    public void start() {
        System.out.println("Starting computer system...");
        power.on();
        loader.load();
        kernel.initialize();
        driverManager.loadDrivers();
        System.out.println("Computer system is started!");
    }
}
