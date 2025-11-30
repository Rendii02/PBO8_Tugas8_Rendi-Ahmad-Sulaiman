package no7pertemuan8;
public class No7pertemuan8 {

  public static void prosesDanTampilkan(int[] deret, String pesan) {
        System.out.println("--- " + pesan + " ---");
        
        System.out.print("Barisan Angka: ");
        for (int i = 0; i < deret.length; i++) {
            System.out.print(deret[i]);
            if (i < deret.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        
        if (deret.length > 0) {
            int nilaiLama = deret[0];
            System.out.println("Nilai elemen pertama diubah dari " + nilaiLama + " menjadi " + deret[0] + " di dalam metode.");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] barisanAwal = {6, 12, 24, 48, 96};
        
        System.out.println("Nilai awal array di main sebelum pemanggilan metode:");
       
        prosesDanTampilkan(barisanAwal, "Sebelum Proses (di main)");
        
        prosesDanTampilkan(barisanAwal, "Saat Diproses (di metode)");
        
        System.out.println("Nilai akhir array di main setelah pemanggilan metode:");
        
        prosesDanTampilkan(barisanAwal, "Setelah Proses (di main)");
        
    }
    
}