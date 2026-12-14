# Akilli Ev Cihazlari Yonetim Sistemi

Bu proje, farkli akilli ev cihazlarini tek bir yonetici sinifi uzerinden
eklemeyi, acip kapatmayi, toplam gucu kontrol etmeyi ve cihazlari guclerine gore
siralayip gostermeyi amaclayan Java konsol uygulamasidir.

## Siniflar

- `Cihaz`: Tum cihazlar icin seri numarasi, ad, oda, guc ve aciklik durumunu tutan
  soyut temel sinif.
- `CamsirMakinesi`: Zamanlanabilir camaasir makinesi.
- `Firin`: Sicaklik ayarlanabilen ve zamanlanabilir firin.
- `Klima`: Sicaklik ayarlanabilen klima.
- `AkilliLamba`: Parlaklik ayarlanabilen akilli lamba.
- `EvYoneticisi`: Cihazlari depolar, duplike kayitlari engeller, guc sinirini kontrol
  eder ve sirali listeleme yapar.
- `Zamanlanabilir`: Zamanlama davranisini tanimlayan arayuz.
- `SicaklikAyarlanabilir`: Sicaklik ayarlama davranisini tanimlayan arayuz.
- `GecersizDegerException`: Gecersiz degeleri bildiren runtime istisnasi.
- `CihazKapaliException`: Kapali cihaza islem yapilmasini bildiren istisna.
- `AsiriYukException`: 3500 W guc siniri asildiginda bildirilen istisna.

## Calistirma

Proje `src` klasorundeki Java kaynaklariyla derlenir:

```powershell
javac -encoding UTF-8 -d out src\*.java
java -Dfile.encoding=UTF-8 -cp out Main
```

## Orijinal Kodlarda Tespit Edilen Hatalar

Dosya ve sinif adlari, Java'nin public sinif ve dosya adi kurallarina uygun
degildi. Metot, degisken ve arayuz imzalari da birbirleriyle tutarsizdi. Buna
ragmen derleyici hatalari ayri ayri tespit edilebildi:

- Kullanilacak sinifler bulunamadi: `Cihaz`, `AsiriYukException`,
  `GecersizDegerException`, `CihazKapaliException`, `AkilliLamba`, `Klima`,
  `Zamanlanabilir`, `SicaklikAyarlanabilir`.
- Dosya icerisindeki public sinif isimleri dosya isimleriyle eslesmiyor.
- Birden fazla degiskenden sonra tur tanimi eksik:
  `private final gucWatt;`, `public Cihaz(...)` ve benzeri tanimlar.
- Bir sinif icinde tanimlanan constructor/metotlar hatali yere veya uygun
  suslu parantezdisinda yer aliyor.
- `public Cihaz`, public sinif Cihaz'a yazilmaliydiginda dosya/sinif adi hatali
  kalsin:
  `public abstract class cihaz implements Comparable<Cihaz>`.
- Keyword yazimi hatalari: `extend`, `retrun`, `derce`, `sicklikAyarla`,
  `pubic`, `cihazKapaliException`, `ılegalArgumentException`.
- Yontem imzalari arayuzlerle eslesmiyor:
  `zmanala`/`zamanla`, `getKalanDakika` tanimi eksik,
  `sicaklikAyarlanabilir`/`sicaklikAyarla`.
- `cihazAc` icinde toplam gucu hesaplarken guc Watt eklenmemeli; orijinal
  dongu sadece cihaz sayisini/toplam gun belirtmis.
- `Firin` ve `Klima` kapali iken sicaklik degistirilmesini engelleyen kontrol
  bulunmali; exception turleri tutarli olmali.
- `Main` sicaklik arayuzunun imzasina gore derlenmemeli ve `GecersizDegerException`
  yerine gecmis harfi farkli exception adi kullanmali.
- Esitlik ve hash kontrolu seri numarasina gore uygulanmali.

## Derleme Sonucu Notu

README'nin bu surumunde kaynak dosyalar degistirilmedi. Orijinal dosyalar
onceki adimda duzeltilmis oldugundan, altta kalan derleyici ciktilari, orijinal
kodlarin ikinci bir kopyasi olmadan otomatik olarak tekraruretilememistir.
