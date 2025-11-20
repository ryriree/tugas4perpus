package perpustakaan;

import java.util.Scanner;

public class cetak {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan NIM: ");
        int nim = in.nextInt();
        in.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = in.nextLine();
        System.out.print("Jumlah buku yang ingin dipinjam: ");
        int jml = in.nextInt();
        in.nextLine();

        Mhs mhs = new Mhs(nim, nama, jml);

        for(int i=0; i<jml; i++){
            System.out.println("Buku ke-" + (i+1));
            System.out.print("No ISBN: ");
            int isbn = in.nextInt();
            in.nextLine();
            System.out.print("Judul Buku: ");
            String jdl = in.nextLine();
        

            Buku buku = new Buku(isbn, jdl);
            mhs.pinjam(buku);

        }

        System.out.println("======================================================");
        mhs.tampilkanMhs();
        System.out.println("------------------------------------------------------");
        System.out.printf("|%-3s | %-15s | %-40s | %n", "No", "ISBN", "Judul");
        System.out.println("------------------------------------------------------");

        for(int i=0; i<mhs.jumlahpj; i++){
            mhs.daftarBuku[i].tampilkanBuku(i+1);
        }
        System.out.println("------------------------------------------------------");


    }
}
