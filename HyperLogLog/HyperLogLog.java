public class HyperLogLog {
    private final int p;
    private final int m;
    private final HLLRegister register;

    public HyperLogLog(int p) {
        this.p = p;
        this.m = 1 << p;
        this.register = new HLLRegister(p);
    }

    private double getAlphaM() {
        if (m == 16) return 0.673;
        if (m == 32) return 0.697;
        if (m == 64) return 0.709;
        return 0.7213 / (1 + 1.079 / m);
    }

    public void add(Object item) {
        long h = HashProvider.hash(item);
        register.update(h);
    }

    public double estimate() {
        double sum = 0;
        for (byte r : register.getRegisters()) {
            sum += Math.pow(2, -r);
        }

        double estimate = getAlphaM() * m * m * (1.0 / sum);

        // Küçük veri seti düzeltmesi (Small Range Correction)
        if (estimate <= 2.5 * m) {
            int zeroCount = 0;
            for (byte r : register.getRegisters()) if (r == 0) zeroCount++;
            if (zeroCount > 0) return m * Math.log((double) m / zeroCount);
        }
        return estimate;
    }

    // Birleştirilebilirlik (Mergeability)
    public void merge(HyperLogLog other) {
        if (this.p != other.p) throw new IllegalArgumentException("P değerleri aynı olmalı!");
        byte[] otherRegs = other.register.getRegisters();
        byte[] thisRegs = this.register.getRegisters();
        for (int i = 0; i < m; i++) {
            thisRegs[i] = (byte) Math.max(thisRegs[i], otherRegs[i]);
        }
    }
}