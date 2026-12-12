package id.ac.upb.asetpinjam.katalog;

import java.util.ArrayList;
import java.util.List;

import id.ac.upb.asetpinjam.model.Aset;

/** Katalog aset di memori. tambah() dan semua() DISEDIAKAN; Anda mengerjakan dua overload cari() (minggu 4). */
public class KatalogAset {

    private final List<Aset> daftar = new ArrayList<>();

    public void tambah(Aset aset) {
        daftar.add(aset);
    }

    public List<Aset> semua() {
        return List.copyOf(daftar);
    }    

    /** TODO minggu 4: seperti cari(kata) tetapi hanya untuk jenis yang diminta (overloading). */
    public List<Aset> cari(String kata) {
        List<Aset> hasil = new ArrayList<>();

        for (Aset aset : daftar) {
            if (aset.getNama().toLowerCase().contains(kata.toLowerCase())) {
                hasil.add(aset);
            }
        }

        return hasil;
    }


    // METHOD KEDUA
    public List<Aset> cari(String kata, id.ac.upb.asetpinjam.model.JenisAset jenis) {
        List<Aset> hasil = new ArrayList<>();


        for (Aset aset : daftar) {
            if (aset.getNama().toLowerCase().contains(kata.toLowerCase())
                    && aset.getJenis() == jenis) {
                hasil.add(aset);
            }
        }


        return hasil;
    }
}


    
