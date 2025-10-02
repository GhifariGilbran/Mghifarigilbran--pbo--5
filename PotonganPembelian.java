public class PotonganPembelian {
    public static void main(String[] args) {
        double total = 50000;

        double potonganRate = (total < 50000) ? 0.05 : 0.20;
        double potongan = total * potonganRate;
        double bayar = total - potongan;

        System.out.println("Total pembelian Rp. = " + total);
        System.out.println("Besarnya potongan Rp. = " + potongan);
        System.out.println("Jumlah yang harus dibayarkan Rp. = " + bayar);
    }
}
