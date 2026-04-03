package edu.transport;

public class MainApp {
    public static void main(String[] args){
        double jarak = 120;

        Kendaraan mobil = new Mobil("Avanza", 50);
        Kendaraan motor = new Motor("Vario", 100);

        double waktuMobil = mobil.hitungWaktuTempuh(jarak);
        double waktuMotor = motor.hitungWaktuTempuh(jarak);

        System.out.println("Mobil " + mobil.getNama() );
        System.out.println("Waktu tempuh: " + waktuMobil + " jam");

        System.out.println();

        System.out.println("Motor " + motor.getNama());
        System.out.println("Waktu tempuh: " + waktuMotor + " jam");


    }
}
