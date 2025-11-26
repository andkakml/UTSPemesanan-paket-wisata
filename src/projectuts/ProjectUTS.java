/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projectuts;
import java.util.Scanner;
import java.text.DecimalFormat;

/**
 *
 * @author MyBook Hype AMD
 */
public class ProjectUTS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat  rupiah = new DecimalFormat("#,###.##");
        String nama_paket,nama_pelanggan,jenispaketwisata = null,diskon="0%",jawaban;
        double harga_paket = 0, subtotal, hargadiskon,rata_perorang, biaya_admin;
        int jumlah_wisatawan;
        char pilihan,jenis;
        boolean rombonganbesar, konfirmasi;
        
        while(true){
            System.out.println("====Sistem pemesanan paket wisata====");
            System.out.print("Masukan nama pemesan  : ");
            nama_pelanggan = input.nextLine();
            System.out.println("Pilihan paket wisata");
            System.out.println("Paket A :  Bandung zoo dan Museum gedung sate");
            System.out.println("Paket B :  Rancaupas dan Ciwalini");
            System.out.println("Paket C :  The Great asia africa dan trans studio bandung");
            System.out.print("Masukan Pilihan (A,B,atau C)  : ");
            pilihan = input.nextLine().charAt(0);
            
            
            switch (pilihan)
            {
            case 'A': case 'a':
                harga_paket = 250000;
                System.out.println("Detail Paket Bandung zoo dan Museum gedung sate");
                break;
            case 'B': case 'b':
                harga_paket = 350000;
                System.out.println("Detail Paket Rancaupas dan Ciwalini");
                break;
            case 'C': case 'c':
                harga_paket = 765000;
                System.out.println("Detail Paket The Great Asia Africa dan Trans Studio Bandung");
                break;
            default:
                System.out.println("Pilihan tidak valid");
                continue;
            }
            
            System.out.print("Pilih jenis paket (R = Reguler, V = VIP)  : ");
            jenis = input.nextLine().charAt(0);
            
            switch (jenis) {
            case 'R':
            case 'r':
                jenispaketwisata = "Reguler";
                System.out.println("Jenis Paket Reguler Harga Rp."+rupiah.format(harga_paket));
                break;

            case 'V':
            case 'v':
                jenispaketwisata = "VIP";
                harga_paket *= 1.5;
                System.out.println("Jenis Paket VIP Harga Rp."+rupiah.format(harga_paket));
                break;

            default:
                System.out.println("Jenis Paket tidak valid pilih sesuai ketentuan");
                continue;
            }
            
            System.out.print("Masukan jumlah wisatawan   :   ");
            jumlah_wisatawan = input.nextInt();
            
            while(jumlah_wisatawan <=0){
                System.out.println("Jumlah wisatawan tidak boleh 0");
                System.out.print("Masukan jumlah wisatawan   :   ");
                jumlah_wisatawan = input.nextInt();
            }
            
            subtotal = harga_paket*jumlah_wisatawan;
            rombonganbesar = (jumlah_wisatawan >=20);
           
               input.nextLine();
               
               while(true){
                System.out.print("Konfirmasi pesanan? (iya/tidak) : ");
                jawaban = input.nextLine().toLowerCase();

                if (jawaban.equals("iya")) {
                    konfirmasi = true;
                    System.out.println("Struk akan dicetak!");
                    break;
                }

                else if (jawaban.equals("tidak")) {
                    konfirmasi = false;
                    System.out.println("Pesanan dibatalkan");
                    break;
                }   
                System.out.println("Jawaban hanya 'iya' atau 'tidak'.");
               }
               
               if(!konfirmasi){
                   continue;
               }
                
            
            
             if ((jumlah_wisatawan>=5 && "VIP".equals(jenispaketwisata))||jumlah_wisatawan >= 25)
            {
                double potongan = subtotal*0.2;
                hargadiskon = subtotal-potongan;
                diskon="20%";
            }else{
                hargadiskon = subtotal;
                diskon="0%";
            }

            biaya_admin = 5000;
            hargadiskon = hargadiskon + biaya_admin;

            rata_perorang = hargadiskon / jumlah_wisatawan;
            
            System.out.println("================Struk Pemesanan==================");
            System.out.println("Paket destinasai yang dipilih : Paket "+pilihan);
            System.out.println("Jenis paket                   : "+jenispaketwisata);
            System.out.println("Jumlah Wisatawan              : "+jumlah_wisatawan);
            System.out.println("=================================================");
            System.out.println("Subtotal                      : Rp."+rupiah.format(subtotal));
            System.out.println("Biaya Admin                   : Rp."+rupiah.format(biaya_admin));
            System.out.println("Diskon                        : Rp."+diskon);
            System.out.println("Total harga                   : Rp."+rupiah.format(hargadiskon));
            System.out.println("Rata rata per-orang           : Rp."+rupiah.format(rata_perorang));
            System.out.println("==================Terima Kasih===================");
            
          if (rombonganbesar)
          {
            System.out.println("Keterangan : Pesanan anda adalah rombongan besar");
          }
            

        break;
        }
    }
    
}
