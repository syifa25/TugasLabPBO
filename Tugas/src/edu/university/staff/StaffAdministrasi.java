package edu.university.staff;

public class StaffAdministrasi extends Pegawai{
    private int jamLembur;

    public StaffAdministrasi(String Nama, double gajiPokok, int jamLembur){
        super(Nama, gajiPokok);
        this.jamLembur = jamLembur;
    }

    @Override
    public double hitungGaji(){
        return gajiPokok + (jamLembur * 50000);
    }
    public int getJamLembur(){
        return jamLembur;
    }
}
