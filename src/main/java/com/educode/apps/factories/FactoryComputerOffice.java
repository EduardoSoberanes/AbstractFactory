package com.educode.apps.factories;

import com.educode.apps.products.*;

public class FactoryComputerOffice implements FactoryComputer{
    @Override
    public void createComputer() {
        Monitor monitorOffice = new MonitorDell();
        PC pcOffice = new PCOffice();
        Keyboard keyboardOffice = new KeyboardOffice();
        monitorOffice.description();
        pcOffice.description();
        keyboardOffice.description();
    }
}
