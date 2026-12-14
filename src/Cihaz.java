public abstract class Cihaz implements Comparable<Cihaz> {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int cihazSayisi = 0;

    private final String seriNo;
    private final String ad;
    private final String oda;
    private final int gucWatt;
    private boolean acik = false;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException(
                    seriNo + ": seri numarası geçersiz; AE- ve 4 rakam olmalı.");
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": " + gucWatt + " W geçersiz, aralık 1-3000 W.");
        }
        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        cihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String seriNo) {
        if (seriNo == null || seriNo.length() != 7 || !seriNo.startsWith("AE-")) {
            return false;
        }
        for (int i = 3; i < 7; i++) {
            if (!Character.isDigit(seriNo.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean acikMi() {
        return acik;
    }

    public void ac() {
        acik = true;
    }

    public void kapat() {
        acik = false;
    }

    public static int getCihazSayisi() {
        return cihazSayisi;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cihaz)) {
            return false;
        }
        Cihaz cihaz = (Cihaz) other;
        return seriNo.equals(cihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return seriNo.hashCode();
    }

    @Override
    public int compareTo(Cihaz other) {
        return Integer.compare(gucWatt, other.gucWatt);
    }

    @Override
    public String toString() {
        String durum = acik ? "açık" : "kapalı";
        return seriNo + " | " + ad + " | " + oda + " | "
                + gucWatt + " W | " + durum;
    }
}
