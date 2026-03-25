//Parent class
abstract class anggotaKeluarga {
    String nama;
    int umur;
    String hubungan;
    double bonusTambahan = 0;

    anggotaKeluarga(String nama, int umur, String hubungan) {
        this.nama = nama;
        this.umur = umur;
        this.hubungan = hubungan;
    }

    public abstract double hitungTHRAwal();

    public double totalTHR() {
        return hitungTHRAwal() + bonusTambahan;
    }
}

//Subclass keponakan
class Keponakan extends anggotaKeluarga {
    Keponakan(String nama, int umur) { 
        super(nama, umur, "Keponakan"); 
    }
    
    @Override
    public double hitungTHRAwal() {
        return (umur > 18) ? 100000 : 50000;
    }
}

//Subclass cucu
class Cucu extends anggotaKeluarga {
    Cucu(String nama, int umur) { 
        super(nama, umur, "Cucu"); 
    }
    
    @Override
    public double hitungTHRAwal() {
        if (umur > 18) return 70000;
        if (umur > 5) return 30000;
        if (umur > 1) return 5000;
        return 0;
    }
}

//Subclass cicit
class Cicit extends anggotaKeluarga {
    Cicit(String nama, int umur) { 
        super(nama, umur, "Cicit"); 
    }
    
    @Override
    public double hitungTHRAwal() {
        if (umur > 18) return 70000;
        if (umur > 5) return 30000;
        if (umur > 1) return 5000;
        return 0;
    }
}

public class Main {
    public static void main(String[] args) {
        anggotaKeluarga[] daftar = new anggotaKeluarga[10];
        
        //Tambah data
        daftar[0] = new Keponakan("Agus", 20);
        daftar[1] = new Cucu("Tini", 10);
        daftar[2] = new Cicit("Michael", 3);

        //Memberi bonus kepada Agus dan Michael
        daftar[0].bonusTambahan = 50000;
        daftar[2].bonusTambahan = 5000;


        //Menampilkan daftar pembagian THR
        double totalUang = 0;
        System.out.println("==== DAFTAR PEMBAGIAN THR ====");
        
        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i] != null) {
                double hasil = daftar[i].totalTHR();
                //Menampilkan nama, hubungan, dan jumlah THR
                System.out.println("Nama: " + daftar[i].nama + " | Hubungan: " + daftar[i].hubungan + " | THR: " + hasil);
                totalUang = totalUang + hasil;
            }
        }
        
        System.out.println("==============================");
        System.out.println("TOTAL PENGELUARAN: " + totalUang);
    }
}