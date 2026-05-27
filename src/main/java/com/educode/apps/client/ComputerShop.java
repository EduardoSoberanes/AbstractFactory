package com.educode.apps.client;

import com.educode.apps.factories.FactoryComputer;

public class ComputerShop {

    private final FactoryComputer factoryComputer;

    public ComputerShop(FactoryComputer factoryComputer) {
        this.factoryComputer = factoryComputer;
    }

    public void sellComputers() {
        System.out.println("Your new computer is: ");
        this.factoryComputer.createComputer();
        System.out.println("Thank you for your purchase!" + "\n");
    }
}
