public class PenentuNilaiMahasiswa {
    public static void main(String[] args) {
        String npm = "1170036";
        String nama = "Gilbran";
        double absen = 90, tugas = 85, uts = 80, uas = 90;

        double nilaiAkhir = 0.10 * absen + 0.20 * tugas + 0.30 * uts + 0.40 * uas;
        String grade, keterangan;

        if (nilaiAkhir >= 76 && nilaiAkhir <= 100) {
            grade = "A"; keterangan = "BAIK SEKALI";
        } else if (nilaiAkhir >= 66) {
            grade = "B"; keterangan = "BAIK";
        } else if (nilaiAkhir >= 56) {
            grade = "C"; keterangan = "CUKUP";
        } else if (nilaiAkhir >= 46) {
            grade = "D"; keterangan = "KURANG";
        } else {
            grade = "E"; keterangan = "KURANG SEKALI";
        }

        System.out.println("NPM Mahasiswa : " + npm);
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Nilai Rata-rata : " + nilaiAkhir);
        System.out.println("Grade : " + grade);
        System.out.println("Keterangan : " + keterangan);
    }
}
