package org.example;

public class Clock extends Device{

    private double calibration;

    public Clock(String serialNumber, String model, double calibration) {
        super(serialNumber, model);
        this.calibration = Math.max(0, (Math.min(10, calibration)));
    }
    public Clock(Device device, double calibration) {
        super(device.getSerialNumber(), device.getModel());
        this.calibration = calibration;
    }

    public double getCalibration() {return calibration;}
    public void setCalibration() {
        if (getState()) {
            calibration = (double) (Math.round(Math.random() * 100))/10;
            System.out.println(calibration);
        }else {
            System.out.println("Clock Off");
        }
    }

    public String measureHeartRate() {
        if (getState()) {
            double random = 0;
            while(random<80 || random>110) {
                random = Math.round(Math.random()*1000);
            }
            return "Heart Rate: "+random;
        }
        return "Clock Off";
    }

    @Override
    public String toString() {
        return "Serial Number: "+getSerialNumber()+", Model: "+getModel()+", Calibration: " + calibration;
    }
}
