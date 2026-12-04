import java.util.Scanner;
public class RekapLaundry11 {

    static String[] namaLayanan = {
        "Cuci Kering",
        "Cuci Setrika",
        "Setrika Saja",
        "Express"
    };

    static String[] namaHari = {
        "Senin", "Selasa", "Rabu",
        "Kamis", "Jumat", "Sabtu"
    };

    static int[] harga = {6000, 8000, 5000, 12000};

    public static void inputData(int[][] data, Scanner input) {

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nMasukkan berat cucian " + namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print(namaHari[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    public static void tampilData(int[][] data) {

        System.out.println("REKAP LAUNDRY");
        System.out.printf("%-18s", "Layanan");

        for (String hari : namaHari) {
            System.out.printf("%10s", hari);
        }

        System.out.printf("%12s%n", "Total");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }

            System.out.printf("%12d%n", totalPerLayanan(data, i));
        }
    }

    public static int totalPerLayanan(int[][] data, int idxLayanan) {

        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    public static void layananTerbanyak(int[][] data) {

        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) >
                totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }

        System.out.println("Layanan dengan total cucian tertinggi: " + namaLayanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    public static int hariTersibuk(int[][] data) {

        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {

            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    public static void hitungPendapatan(int[][] data) {

        int totalPendapatan = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");
        for (int i = 0; i < data.length; i++) {

            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;

            System.out.println(namaLayanan[i] + " : Rp " + pendapatan);
        }

        System.out.println("-------------------");
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] data = new int[4][6];

        inputData(data, input);
        tampilData(data);
        layananTerbanyak(data);

        int hari = hariTersibuk(data);

        System.out.println("Hari tersibuk: " + namaHari[hari]);
        hitungPendapatan(data);

    }
}
