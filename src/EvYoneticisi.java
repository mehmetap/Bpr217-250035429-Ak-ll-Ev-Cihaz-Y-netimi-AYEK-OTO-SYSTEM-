import java.util.Arrays;

public class EvYoneticisi {
    private final Cihaz[] cihazlar = new Cihaz[20];
    private int cihazSayisi = 0;

    public void cihazEkle(Cihaz cihaz) {
        if (cihazSayisi == cihazlar.length) {
            throw new IllegalArgumentException("Cihaz dizisi dolu, yeni cihaz eklenemedi.");
        }
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].equals(cihaz)) {
                throw new IllegalArgumentException(
                        cihaz.getSeriNo() + " seri numaralı cihaz zaten eklenmiş.");
            }
        }
        cihazlar[cihazSayisi] = cihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz cihaz = cihazBul(seriNo);
        if (cihaz.acikMi()) {
            return;
        }
        int yeniToplamGuc = acikCihazlarinToplamGucu() + cihaz.getGucWatt();
        if (yeniToplamGuc > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    cihaz.getSeriNo() + " " + cihaz.getAd()
                            + " açılamadı: toplam güç " + yeniToplamGuc
                            + " W olacak, sınır " + Cihaz.AZAMI_TOPLAM_GUC + " W.");
        }
        cihaz.ac();
    }

    private Cihaz cihazBul(String seriNo) {
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].getSeriNo().equals(seriNo)) {
                return cihazlar[i];
            }
        }
        throw new IllegalArgumentException(seriNo + " seri numaralı cihaz bulunamadı.");
    }

    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i].acikMi()) {
                toplamGuc += cihazlar[i].getGucWatt();
            }
        }
        return toplamGuc;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz cihaz : kopya) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int i = 0; i < cihazSayisi; i++) {
            if (cihazlar[i] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[i]);
            }
        }
    }
}
