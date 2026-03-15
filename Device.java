package org.example;
import java.util.Objects;

public class Device {

    private String serialNumber;
    private String model;
    private boolean state = false;

    public Device(){};
    public Device(String serialNumber, String model) {
        this.serialNumber = serialNumber;
        this.model = model;
    }
    public String getSerialNumber() {return serialNumber;}
    public String getModel() {return model;}
    public boolean getState(){return state;}
    public void setModel(String model) {this.model = model;}
    public void setSerialNumber(String serialNumber) {this.serialNumber = serialNumber;}
    public void turnOn() {
        if (!state) {
            state = true;
            System.out.println("Device On!");
        }else {
            System.out.println("Device Already On!");
        }
        System.out.println("Serial Number: " + getSerialNumber());
        System.out.println("Model: " + getModel());

    }
    public void turnOff() {
        if (state) {
            state = false;
            System.out.println("Device Off!");
        }else {
            System.out.println("Device Already Off!");
        }
        System.out.println("Serial Number: " + getSerialNumber());
        System.out.println("Model: " + getModel());

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}
        if (obj == null || this.getClass() != obj.getClass()){return false;}
        Device other = (Device) obj;
        return Objects.equals(this.serialNumber,other.serialNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(serialNumber);
    }

    @Override
    public String toString() {
        return "Serial Number: " + serialNumber + ", Model: " + model;
    }

}
