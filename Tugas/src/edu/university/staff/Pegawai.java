package edu.university.staff;

public class Pegawai {
    protected String Nama;
    protected double gajiPokok;

    public Pegawai(String Nama, double gajiPokok){
        this.Nama = Nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNama(){
        return Nama;
    }

    public double getGajiPokok(){
        return gajiPokok;
    }
    public double hitungGaji(){
        return gajiPokok;
    }
}
