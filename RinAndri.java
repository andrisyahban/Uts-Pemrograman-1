package week7;

import java.util.Scanner;

public class RinAndri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int PinB = 1234;
        boolean box = false;
        int saldoAwal = 1500000;
        int pilihan;
        int jmlhTransaksi = 0;
        int totaladm = 0;

        System.out.println("==========================================");
        System.out.println("          BANK UISI - ATM        ");
        System.out.println("==========================================");     

        for (int percobaan = 1; percobaan <= 3; percobaan++) {
            System.out.print("Masukkan PIN : ");
            int pin = input.nextInt();

            if (pin == PinB) {
                box = true;
                System.out.println("PIN benar. Selamat datang!" + "\nSaldo Awal : Rp"+ saldoAwal);
                break;
            } else {
                int sisaPercobaan = 3 - percobaan;
                if (sisaPercobaan > 0) {
                    System.out.println("PIN salah. Sisa percobaan: " + sisaPercobaan);
                } 
                 else {
                    System.out.println("PIN anda salah. Silahkan coba lagi nanti");
                }
            }
        }     
        if (box) {
            do {
                System.out.println("\n1. Cek Saldo  2. Setor  3. Tarik  0. Keluar");
                System.out.print("Pilih menu : ");
                pilihan = input.nextInt();
      
                switch (pilihan) {
                    case 1:
                        System.out.println("Saldo Anda : Rp" + saldoAwal);
                        jmlhTransaksi++;
                        break;

                    case 2:
                        System.out.print("Jumlah setor : ");
                        int jumlahSetor = input.nextInt();

                        if (jumlahSetor > 0) {
                            saldoAwal += jumlahSetor;
                            jmlhTransaksi++;
                            System.out.println("Saldo sekarang : Rp" + saldoAwal);
                        } else {
                            System.out.println("Jumlah setor tidak valid.");
                        }
                        break;

                    case 3:
                        
                        System.out.print("Masukkan nominal tarik : Rp ");
                        int nominalTarik = input.nextInt();
                        if (nominalTarik > 0) {
                            System.out.println("[dialog nominal: Rp " + nominalTarik + " dipilih]");

                            
                            int biayaAdmin = (nominalTarik > 100000) ? 2500 : 0;

                            if (saldoAwal >= (nominalTarik + biayaAdmin)) {
                                saldoAwal-= (nominalTarik + biayaAdmin);
                                totaladm += biayaAdmin;
                                jmlhTransaksi++;
                                System.out.println("Biaya admin : Rp" + biayaAdmin);
                                System.out.println("Saldo sekarang : Rp" + saldoAwal);
                            } else {
                                System.out.println("Saldo tidak mencukupi. JANGAN MIMPI, KERJA SANA");
                            }
                        } else {
                            System.out.println("Nominal tidak tersedia.");
                        }
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Pilihan tidak dikenal.");
                }

            } while (pilihan != 0);

            // Cetak Ringkasan Sesi saat memilih 0
            System.out.println("\n------------------------------------------");
            System.out.println("             RINGKASAN SESI");
            System.out.println("------------------------------------------");
            System.out.println("Jumlah transaksi  : " + jmlhTransaksi);
            System.out.println("Total biaya admin : Rp" + totaladm);
            System.out.println("Saldo akhir       : Rp" + saldoAwal);
            System.out.println("------------------------------------------");
            System.out.println("Terima kasih telah menggunakan ATM UISI!");
        }

        input.close();
    }
}