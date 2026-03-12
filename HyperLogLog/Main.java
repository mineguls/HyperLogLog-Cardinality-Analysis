public class Main {
    public static void main(String[] args) {
        int precision = 12; // Hata payı ~ %1.6
        HyperLogLog hll1 = new HyperLogLog(precision);
        HyperLogLog hll2 = new HyperLogLog(precision);

        System.out.println("Veriler ekleniyor...");
        for (int i = 0; i < 50000; i++) hll1.add("User_" + i);
        for (int i = 50000; i < 100000; i++) hll2.add("User_" + i);

        System.out.println("HLL 1 Tahmini (0-50k): " + (long)hll1.estimate());
        System.out.println("HLL 2 Tahmini (50k-100k): " + (long)hll2.estimate());

        // Merge Testi
        hll1.merge(hll2);
        System.out.println("Birleştirilmiş HLL Tahmini (0-100k): " + (long)hll1.estimate());
    }
}