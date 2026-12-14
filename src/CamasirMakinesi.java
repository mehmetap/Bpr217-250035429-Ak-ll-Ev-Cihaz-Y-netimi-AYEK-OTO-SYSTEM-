public class CamasirMakinesi extends Cihaz implements Zamanlanabilir {
    private int kalanDakika = 0;

    public CamasirMakinesi(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    @Override
    public void zamanla(int dakika) {
        if (dakika < 1 || dakika > 180) {
            throw new GecersizDegerException(
                    getSeriNo() + " " + getAd() + ": " + dakika
                            + " dakika geçersiz, aralık 1-180.");
        }
        kalanDakika = dakika;
    }

    @Override
    public int getKalanDakika() {
        return kalanDakika;
    }
}
