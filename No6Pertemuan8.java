package no6pertemuan8;

public class No6Pertemuan8 {
    public class HitungRataRata {

    private static class Nilai {
        private double nilai1;
        private double nilai2;
        private double nilai3;

        public Nilai(double n1, double n2, double n3) {
            this.nilai1 = n1;
            this.nilai2 = n2;
            this.nilai3 = n3;
            System.out.println("Objek Nilai dibuat dengan nilai: " + n1 + ", " + n2 + ", " + n3);
        }

        // Metode getter
        public double getNilai1() { return nilai1; }
        public double getNilai2() { return nilai2; }
        public double getNilai3() { return nilai3; }
    }
    private static class HasilRataRata {
        private double rataRata;
        public HasilRataRata(double rata) {
            this.rataRata = rata;
        }
        public double getRataRata() { return rataRata; }
    }
    
    public static HasilRataRata hitung(Nilai dataNilai) {
        double n1 = dataNilai.getNilai1();
        double n2 = dataNilai.getNilai2();
        double n3 = dataNilai.getNilai3();

        double rataRata = (n1 + n2 + n3) / 3.0;
        return new HasilRataRata(rataRata);
    }

    public static void main(String[] args) {
        Nilai inputNilai = new Nilai(80.5, 90.0, 75.5);

        System.out.println("--------------------------------------");
        HasilRataRata hasil = hitung(inputNilai);

        System.out.println("--------------------------------------");
        System.out.println("Rata-rata dari nilai-nilai tersebut adalah: " + hasil.getRataRata());
        
        }
    }
}