public class HashProvider {
    /**
     * Verilen nesneyi 64-bitlik bir hash değerine dönüştürür.
     * Uniform dağılım sağlamak için bit karıştırma (mixing) uygular.
     */
    public static long hash(Object item) {
        if (item == null) return 0;
        long h = item.hashCode();
        // Bit karıştırma (MurmurHash3 finalizer benzeri)
        h ^= (h >>> 33);
        h *= 0xff51afd7ed558ccdL;
        h ^= (h >>> 33);
        h *= 0xc4ceb9fe1a85ec53L;
        h ^= (h >>> 33);
        return h;
    }
}