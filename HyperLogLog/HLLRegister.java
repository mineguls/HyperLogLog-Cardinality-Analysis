public class HLLRegister {
    private final byte[] registers;
    private final int p;

    public HLLRegister(int p) {
        this.p = p;
        this.registers = new byte[1 << p];
    }

    public void update(long hashValue) {
        // İlk p bit kova indeksi (j)
        int j = (int) (hashValue >>> (64 - p));
        // Kalan 64-p bit içinde en soldaki 1'in konumunu bul (rho)
        long w = (hashValue << p) | (1L << (p - 1)); // En az 1 bit set ediyoruz
        byte rho = (byte) (Long.numberOfLeadingZeros(w) + 1);
        
        // Sadece daha büyük bir değer bulursak güncelle
        registers[j] = (byte) Math.max(registers[j], rho);
    }

    public byte[] getRegisters() { return registers; }
    public int getCount() { return registers.length; }
}