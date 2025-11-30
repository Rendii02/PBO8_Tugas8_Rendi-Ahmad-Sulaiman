package no5pertemuan8;

public class No5Pertemuan8 {
    public class LuasHitam {
    
    public static class Bidang {
        private double panjang;
        private double lebar;
        
        public Bidang(double p, double l) {
            this.panjang = p;
            this.lebar = l;
        }

        public double hitungLuas() {
            return panjang * lebar;
        }
    }
    
    public static void main(String[] args) {
        
        System.out.println("Luas Bidang Hitam ");
        
        Bidang besar = new Bidang(10.0, 8.0);
        double luasBesar = besar.hitungLuas(); 
        
        Bidang putih1 = new Bidang(4.0, 4.0);
        double luasPutih1 = putih1.hitungLuas(); 
        
        Bidang putih2 = new Bidang(5.0, 5.0);
        double luasPutih2 = putih2.hitungLuas(); 
        
        double totalLuasPutih = luasPutih1 + luasPutih2;
        double luasHitam = luasBesar - totalLuasPutih;
        
        System.out.println("\nLuas Bidang Besar: " + luasBesar);
        System.out.println("Total Luas Bidang Putih (16.0 + 25.0): " + totalLuasPutih);
        System.out.println("-------------------------------------------");
        System.out.println("*Luas Bidang Hitam adalah: " + luasHitam + "*");
        
        
       }
    
    }
}
