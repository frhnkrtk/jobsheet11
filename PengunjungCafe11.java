public class PengunjungCafe11 {

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {

        System.out.println("Total 1 argumen: Rp " + hitungTotalBelanja(10000));
        System.out.println("Total 3 argumen: Rp " + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("Total 5 argumen: Rp " + hitungTotalBelanja(10000, 15000, 20000, 25000, 30000));
    }
}