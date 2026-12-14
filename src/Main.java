public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 3 /mehmetcanSütsatan/250053429");

        EvYoneticisi ev = new EvYoneticisi();

        AkilliLamba lamba1 = new AkilliLamba("AE-0001", "Salon lambası", "Salon", 100);
        AkilliLamba lamba2 = new AkilliLamba("AE-0002", "Mutfak lambası", "Mutfak", 150);
        Klima klima = new Klima("AE-0003", "Klima", 1200);

        CamasirMakinesi camasir1 =
                new CamasirMakinesi("AE-0004", "Çamaşır makinesi", "Banyo", 900);
        Firin firin = new Firin("AE-0005", "Fırın", "Mutfak", 1100);
        CamasirMakinesi camasir2 =
                new CamasirMakinesi("AE-0006", "İkinci çamaşır makinesi", "Banyo", 800);

        Cihaz[] cihazlar = {lamba1, lamba2, klima, camasir1, firin, camasir2};
        for (Cihaz cihaz : cihazlar) {
            ev.cihazEkle(cihaz);
        }

        System.out.println("oluşturulan cihaz sayısı:" + Cihaz.getCihazSayisi());

        AkilliLamba yinelenenLamba =
                new AkilliLamba("AE-0001", "Yedek lamba", "Antre", 50);
        try {
            ev.cihazEkle(yinelenenLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("cihaz ekleme hatası:" + hata.getMessage());
        }

        System.out.println("nesneler aynı mı (==)?" + (lamba1 == yinelenenLamba));
        System.out.println("cihazlar eşit mi (equals)?" + lamba1.equals(yinelenenLamba));

        for (Cihaz cihaz : cihazlar) {
            try {
                ev.cihazAc(cihaz.getSeriNo());
                System.out.println(cihaz.getAd() + " açıldı.");
            } catch (AsiriYukException hata) {
                System.out.println(hata.getMessage());
            } catch (IllegalArgumentException hata) {
                System.out.println("cihaz bulma hatası:" + hata.getMessage());
            }
        }

        System.out.println("açık cihazların toplam gücü:" +
                ev.acikCihazlarinToplamGucu() + " W");

        klima.kapat();
        sicaklikAyariniDene(klima, 22);

        try {
            lamba1.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("parlaklık hatası:" + hata.getMessage());
        }

        SicaklikAyarlanabilir[] sicaklikAyarlanabilenler = {klima, firin};
        int[] hedefSicakliklar = {23, 200};

        for (int i = 0; i < sicaklikAyarlanabilenler.length; i++) {
            try {
                sicaklikAyarlanabilenler[i].sicaklikAyarla(hedefSicakliklar[i]);
                System.out.println("SICAKLIK AYARLANDI: " +
                        sicaklikAyarlanabilenler[i].getSicaklik() + "°C");
            } catch (CihazKapaliException hata) {
                System.out.println("sıcaklık ayarı yapılamadı:" + hata.getMessage());
            } catch (GecersizDegerException hata) {
                System.out.println("sıcaklık ayarı hatası:" + hata.getMessage());
            }
        }

        camasir1.zamanla(45);
        System.out.println(camasir1.zamanlayiciDurumu());

        System.out.println("cihazlar güçlerine göre sıralandı:");
        ev.gucuneGoreSiraliYazdir();
    }

    private static void sicaklikAyariniDene(SicaklikAyarlanabilir cihaz, int derece) {
        try {
            cihaz.sicaklikAyarla(derece);
            System.out.println(cihaz.getSicaklik() + "°C olarak ayarlandı.");
        } catch (CihazKapaliException hata) {
            System.out.println("sıcaklık değeri geçersizdir:" + hata.getMessage());
        } catch (GecersizDegerException hata) {
            System.out.println("sıcaklık değeri geçersizdir:" + hata.getMessage());
        } finally {
            System.out.println("işlem günlüğe yazıldı");
        }
    }
}
