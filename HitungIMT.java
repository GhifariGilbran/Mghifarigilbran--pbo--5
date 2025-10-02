public class HitungIMT {
    public static void main(String[] args) {
        double berat = 65;  // kg
        double tinggi = 1.70; // meter

        double imt = berat / (tinggi * tinggi);
        String kategori;

        if (imt <= 18.4) {
            kategori = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            kategori = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            kategori = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            kategori = "Gemuk";
        } else {
            kategori = "Sangat Gemuk";
        }

        System.out.println("IMT = " + imt);
        System.out.println("Kriteria: " + kategori);
    }
}
