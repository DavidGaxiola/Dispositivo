package org.example;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Device d1 = new Device("111", "Samsung Watch 1");
        Device d2 = new Device("222", "Apple iPhone 12");

        d1.turnOn();
        d2.turnOff();
        if (d1.equals(d2)) {
            System.out.println(d1.getModel() + " & " + d2.getModel() + " are the same device.");
        }else {
            System.out.println(d1.getModel() + " & " + d2.getModel() + " are not the same device.");
        }
        Device d3 = new Device();
        d3.setSerialNumber("333");
        d3.setModel("Apple Watch 5");
        System.out.println(d3);
        Device d4 = new Device("444", "Samsung Galaxy S24");
        Clock c1 = new Clock("555", "Huawei W1", 7.0);
        Clock c2 = new Clock("777", "Apple Watch 7", 11.0);
        c1.turnOff();
        c2.turnOff();
        Clock c3 = new Clock(d3, 3.3);
        c3.turnOn();
        c3.setCalibration();
        System.out.println(c3);
        if (c1.equals(c2)) {
            System.out.println("Clock 1 & Clock 2 are the same.");
        }else {
            System.out.println("Clock 1 & Clock 2 are not the same.");
        }
        if (d3.equals(c3)) {
            System.out.println("Device 3 & Clock 3 are the same.");
        }else {
            System.out.println("Device 3 & Clock 3 are not the same.");
        }
        System.out.println(d3.getSerialNumber());
        System.out.println(c3.getSerialNumber());
        Phone p1 = new Phone("888", "Samsung Galaxy S20","6441998877");
        Phone p2 = new Phone("999", "Apple iPhone 26 PRO", "6447551122");
        p1.turnOn();
        p2.turnOff();
        Phone p3 = new Phone(d4, "6444887744");
        System.out.println(p3);
        System.out.println(p1.call("6441755861"));
        System.out.println(p1.call("6442338500"));
        System.out.println(p1.hangUp());
        if (d4.equals(p3)) {
            System.out.println("Device 4 & Phone 3 are the same.");
        }else {
            System.out.println("Device 4 & Phone 3 are not the same.");
        }

        ArrayList<Device> allDevices = new ArrayList<>(List.of(d1, d2, d3, d4, p1, p2, p3, c1, c2, c3));
        for (Device device : allDevices) {
            System.out.println(device);
        }
    }

}
