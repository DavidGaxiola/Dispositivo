package org.example;

public class Phone extends Device{

    private String phoneNumber;
    private String otherNumber;
    private boolean busy = false;

    public Phone(String serialNumber,String model, String phoneNumber) {
        super(serialNumber, model);
        this.phoneNumber = phoneNumber;
    }
    public Phone(Device device, String phoneNumber) {
        super(device.getSerialNumber(), device.getModel());
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {return phoneNumber;}
    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}

    public boolean isBusy() {
        return busy;
    }

    public String call(String otherNumber) {
       if (getState() && !busy) {
           this.otherNumber = otherNumber;
           return "Calling to ("+otherNumber+") from "+getModel();
       } else if (getState() && busy) {
           return "Phone On Call...";
       } else if (!getState() && busy) {
           busy = false;
           return "Phone Off";
       }else {
           return "Phone Off";
       }
    }
    public String hangUp() {
        if (getState() && busy) {
            busy = false;
            return "Call to ("+otherNumber+") Ended ";
        } else if (getState() && !busy) {
            return "Phone Not On Call...";
        } else if (!getState() && busy) {
            busy = false;
            return "Phone Off";
        }else {
            return "Phone Off";
        }
    }

    @Override
    public String toString() {
        return "Serial Number: " + getSerialNumber() + ", Model: " + getModel() + ", Phone Number: " + phoneNumber;
    }
}
