package praktikumPolimorfismeRPL2;

public class staff extends pegawai {
    private static final int gajiStaff = 800000;
    private static final int bonusStaff = 50000;

    @Override
    public int gaji() {
        return gajiStaff;
    }

    public int bonus() {
        return bonusStaff;
    }
}
