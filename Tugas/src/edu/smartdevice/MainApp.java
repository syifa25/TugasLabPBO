package edu.smartdevice;

public class MainApp {
    public static void main(String[] args){
        SmartWatch sw = new SmartWatch();
        sw.chargeBattery(150);
        sw.connectWifi("Umri Wifi");

        System.out.println("Battery Level  : " + sw.getBatteryLevel() + "%");
        System.out.println("Connected      : " + sw.isConnected());
        System.out.println("SSID           : " + sw.getSsid());
    }
}
