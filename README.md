# 📌 Sistem Pembagian THR Keluarga (Java OOP)

## 📝 Deskripsi Kasus

Program ini dibuat untuk mensimulasikan pembagian **THR (Tunjangan Hari Raya)** kepada anggota keluarga berdasarkan:

* **Hubungan keluarga** (Keponakan, Cucu, Cicit)
* **Umur**
* **Bonus tambahan (opsional)**

Setiap jenis anggota keluarga memiliki aturan perhitungan THR yang berbeda. Program menggunakan konsep **Object-Oriented Programming (OOP)** untuk mengatur struktur data dan logika.

---

## 🧩 Class Diagram

```mermaid
classDiagram
    class anggotaKeluarga {
        - String nama
        - int umur
        - String hubungan
        - double bonusTambahan
        + anggotaKeluarga(nama, umur, hubungan)
        + hitungTHRAwal()*
        + totalTHR()
    }

    class Keponakan {
        + hitungTHRAwal()
    }

    class Cucu {
        + hitungTHRAwal()
    }

    class Cicit {
        + hitungTHRAwal()
    }

    anggotaKeluarga <|-- Keponakan
    anggotaKeluarga <|-- Cucu
    anggotaKeluarga <|-- Cicit
```

---

## 💻 Kode Program Java

```java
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
        
        daftar[0] = new Keponakan("Agus", 20);
        daftar[1] = new Cucu("Tini", 10);
        daftar[2] = new Cicit("Michael", 3);

        daftar[0].bonusTambahan = 50000;
        daftar[2].bonusTambahan = 5000;

        double totalUang = 0;
        System.out.println("==== DAFTAR PEMBAGIAN THR ====");
        
        for (int i = 0; i < daftar.length; i++) {
            if (daftar[i] != null) {
                double hasil = daftar[i].totalTHR();
                System.out.println("Nama: " + daftar[i].nama + 
                                   " | Hubungan: " + daftar[i].hubungan + 
                                   " | THR: " + hasil);
                totalUang += hasil;
            }
        }
        
        System.out.println("==============================");
        System.out.println("TOTAL PENGELUARAN: " + totalUang);
    }
}
```

---

## 📷 Screenshot Output

```
==== DAFTAR PEMBAGIAN THR ====
Nama: Agus | Hubungan: Keponakan | THR: 150000.0
Nama: Tini | Hubungan: Cucu | THR: 30000.0
Nama: Michael | Hubungan: Cicit | THR: 10000.0
==============================
TOTAL PENGELUARAN: 190000.0
```

---

## 🧠 Prinsip OOP yang Diterapkan

### 1. **Abstraction**

* Class `anggotaKeluarga` adalah **abstract class**
* Method `hitungTHRAwal()` tidak memiliki implementasi
* Tujuannya: memaksa subclass menentukan aturan THR masing-masing

---

### 2. **Inheritance**

* `Keponakan`, `Cucu`, dan `Cicit` mewarisi `anggotaKeluarga`
* Menghindari duplikasi kode (reuse atribut & method)

---

### 3. **Polymorphism (Runtime)**

* Method `hitungTHRAwal()` di-*override* di setiap subclass
* Saat dipanggil lewat:

  ```java
  daftar[i].totalTHR();
  ```

  Java akan menentukan method mana yang dipakai **saat runtime**

---

### 4. **Encapsulation (Sebagian)**

* Data disimpan dalam class
* Namun masih bisa ditingkatkan dengan:

  * `private` attribute
  * getter & setter

---

## ⭐ Keunikan Program dari yang lain

### 1. **Menggunakan sistem bonus THR**
### 2. **Menggunakan umur untuk menentukan nominal THR**
