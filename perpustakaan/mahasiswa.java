package perpustakaan;

class Mhs{
    int nim;
    String nama;
    Buku [] daftarBuku;
    int jumlahpj = 0;

    Mhs(int nim, String nama, int kap){
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new Buku[kap];
    }

    void tampilkanMhs(){
        System.out.println("NIM : " + nim);
        System.out.println("Nama: " + nama);
    }

    void pinjam(Buku buku){
        if(jumlahpj<daftarBuku.length){
            daftarBuku[jumlahpj] = buku;
            jumlahpj++;
        }else{
            System.out.println("Jumlah buku yang anda sudah masukan sudah melebihi kapasitas!");
        }
    }
    
}
public class mahasiswa {
    
}
