package com.educode.apps;

import com.educode.apps.client.ComputerShop;
import com.educode.apps.factories.FactoryComputer;
import com.educode.apps.factories.FactoryComputerGamer;
import com.educode.apps.factories.FactoryComputerOffice;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the computer shop!" + "\n");

        FactoryComputer factoryComputer = new FactoryComputerGamer();
        ComputerShop computerShop = new ComputerShop(factoryComputer);
        computerShop.sellComputers();

        factoryComputer = new FactoryComputerOffice();
        computerShop = new ComputerShop(factoryComputer);
        computerShop.sellComputers();

        System.out.println("Bye, see you son!");

    }
}