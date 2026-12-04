import java.util.Scanner;
public class TabungKerucut11 {
    public static double luasLingkaran (double r) {
        return Math.PI * r * r;
    }
    public static double volumeTabung(double r, double t){
        return luasLingkaran(r) * t;
    }
    public static double luasPermukaanTabung(double r, double t){
        return 2 * Math.PI * r * (r+t);
    }
    public static double volumeKerucut (double r, double t){
        return volumeTabung(r, t)/3;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int pilihan;
        double r,t;

        do{
            System.out.println("MENU PERHITUNGAN BANGUN RUANG");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");

            System.out.println("Masukkan Pilihan ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Masukkan jari jari");
                    r = input.nextDouble();

                    System.out.println("Luas Lingkaran =" + luasLingkaran(r));
                    break;
            
                case 2:
                    System.out.println("Masukkan jari jari");
                    r = input.nextDouble();
                    System.out.println("Masukkan tinggi = ");
                    t = input.nextDouble();
                    System.out.println("Volume tabung = " + volumeTabung(r, t));
                    break;
                case 3:
                    System.out.println("Masukkan jari jari");
                    r = input.nextDouble();
                    System.out.println("Masukkan tinggi");
                    t = input.nextDouble();
                    System.out.println("Luas Permukaan Tabung =" + luasPermukaanTabung(r, t));
                    break;
                case 4:
                    System.out.println("Masukkan jari jari");
                    r = input.nextDouble();
                    System.out.println("Masukkan tinggi");
                    t = input.nextDouble();
                    System.out.println("Volume kerucut = "+ volumeKerucut(r, t));
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia");
            }
        } while (pilihan != 0);
    }
}            

    
