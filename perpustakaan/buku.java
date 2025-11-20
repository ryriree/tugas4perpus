package perpustakaan;

class Buku{
    int isbn;
    String judul;

    Buku(int isbn, String judul){
        this.isbn = isbn;
        this.judul = judul;
    }

    void tampilkanBuku(int no){
        System.out.printf("| %-3d | %-15d | %-40s | %n", no, isbn, judul);
        
    }

}
public class buku {
    
}
