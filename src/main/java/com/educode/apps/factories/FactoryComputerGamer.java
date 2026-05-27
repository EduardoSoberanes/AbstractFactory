package com.educode.apps.factories;

import com.educode.apps.products.*;

public class FactoryComputerGamer implements FactoryComputer{
    @Override
    public void createComputer() {
        Monitor monitorGamer = new MonitorMSI();
        PC pcGamer = new PCGamer();
        Keyboard keyboardGamer = new KeyboardGamer();
        monitorGamer.description();
        pcGamer.description();
        keyboardGamer.description();
    }
}
