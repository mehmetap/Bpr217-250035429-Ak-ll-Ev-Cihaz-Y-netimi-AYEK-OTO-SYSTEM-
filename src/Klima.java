public class Klima extends Cihaz implements SicaklikAyarlanabilir {
    private int sicaklik = 24;

    public Klima(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
    }

    public Klima(String seriNo, String ad, int gucWatt) {
        super(seriNo, ad, "Salon", gucWatt);
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(
                    getSeriNo() + " " + getAd() + ": kapalı cihazın sıcaklığı ayarlanamaz.");
        }
        if (derece < 16 || derece > 30) {
            throw new GecersizDegerException(
                    getSeriNo() + " " + getAd() + ": " + derece
                            + " derece geçersiz, aralık 16-30.");
        }
        sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }
}
