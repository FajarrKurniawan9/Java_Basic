package praktikumPolimorfismeRPL2;

public class praktikumPolimorfismeRPL2 {
    public int hitungGaji(pegawai peg) {
        int uang = peg.gaji();

        if (peg instanceof direktur)
            uang += ((direktur) peg).tunjangan();

        if (peg instanceof staff)
            uang += ((staff) peg).bonus();

        return uang;
    }

    public static void main(String[] args) {
        praktikumPolimorfismeRPL2 pp = new praktikumPolimorfismeRPL2();
        staff Beni = new staff();
        direktur Wahyu = new direktur();

        System.out.println("Gaji Staff = " + pp.hitungGaji(Beni));
        System.out.println("Gaji Direktur = " + pp.hitungGaji(Wahyu));
    }
}
