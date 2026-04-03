package edu.university.main;

import edu.university.model.Mahasiswa;
import edu.university.staff.Dosen;
import edu.university.staff.Pegawai;
import edu.university.staff.StaffAdministrasi;

public class MainApp {
    public static void main(String[] args){

        Mahasiswa mhs1 = new Mahasiswa("241401029", "Umri", 4.0);
        Mahasiswa mhs2 = new Mahasiswa("241401137", "Bella", 3.3);
        Mahasiswa mhs3 = new Mahasiswa("241401999", "Gibran", 2.3);

        Mahasiswa[] daftarMahasiswa = {mhs1, mhs2, mhs3};

        System.out.println("Data Mahasiswa : ");
        for (Mahasiswa mhs : daftarMahasiswa){
            System.out.println("NIM : " + mhs.getNim());
            System.out.println("Nama : " + mhs.getNama());
            System.out.println("IPK : " + mhs.getIpk());
            System.out.println("Kategori : " + mhs.getKategoriIPK());
            System.out.println();
        }

        System.out.println("======================");

        System.out.println("Data Gaji Pegawai : ");
        Pegawai[] daftarPegawai = {
                new Dosen("Pak Tito", 2000000, 10),
                new Dosen("Bu Tuti", 2000000, 20),
                new StaffAdministrasi("Budi", 500000, 3),
                new StaffAdministrasi("Susi", 350000, 5)
        };

        for (Pegawai p : daftarPegawai){
            System.out.println("Nama        : " + p.getNama());
            System.out.println("Gaji Pokok  : " + p.getGajiPokok());
            System.out.println("Total Gaji  : " + p.hitungGaji());
            System.out.println();
        }


    }

}
