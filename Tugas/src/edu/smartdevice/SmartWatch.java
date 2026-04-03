package edu.smartdevice;

public class SmartWatch implements Connectable, Rechargeable{
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    public SmartWatch(){
        this.batteryLevel = 0;
        this.connected = false;
        this.ssid = "";
    }

    @Override
    public void chargeBattery(int menit){
        batteryLevel += menit;

        if (batteryLevel > 100){
            batteryLevel = 100;
        }
    }

    @Override
    public int getBatteryLevel(){
        return batteryLevel;
    }

    @Override
    public void connectWifi(String ssid){
        if (ssid != null && !ssid.isEmpty()){
            this.connected = true;
            this.ssid = ssid;
        } else {
            this.connected = false;
        }
    }

    @Override
    public boolean isConnected(){
        return connected;
    }

    public String getSsid(){
        return ssid;
    }

}
