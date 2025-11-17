package praktikumPolimorfismeRPL2;

public class direktur extends pegawai {
    private static final int gajiDir = 1000000;
    private static final int tunjangan = 50000;

    @Override
    public int gaji() {
        return gajiDir;
    }

    public int tunjangan() {
        return tunjangan;
    }
}
