package storage;


import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;



  // GİRİLEN BİLGİLERİ KONTROL EDİYORUZ
public class GirdiDogrulayici {


    public static String isimKontrol(String isim){
        if (isim==null || isim.trim().isEmpty()){
            throw new IllegalArgumentException("İsim boş olamaz");


        }
        if (isim.contains(";")) {
            throw new IllegalArgumentException("İsimde ; karakteri kullanılamaz.");
        }
        boolean harfVar = false;
        for (int i = 0; i < isim.length(); i++) {
            if (Character.isLetter(isim.charAt(i))) {
                harfVar = true;
            }
        }
        if (!harfVar) {
            throw new IllegalArgumentException("İsimde en az bir harf olmalı.");
        }
        return isim.trim(); //baş ve sondaki boşluk karakterlerini siler isimi öyle döndürür
    }


  public static double fiyatKontrol(String metin){

        if(metin==null || metin.trim().isEmpty()){
            throw new IllegalArgumentException("FİYAT BOŞ OLAMAZ");
        }
        metin=metin.trim().replace(",",".");
        double fiyat ;
        try {
            fiyat = Double.parseDouble(metin);

        }
        catch (NumberFormatException  e){
            throw new IllegalArgumentException("Fiyat sayı olmalı. Örnek: 199.99");
        }
        if (fiyat<0){
            throw new IllegalArgumentException("Fiyat 0 dan küçük olamaz");
        }
        return fiyat ;
  }

      // Kullanıcının gg.aa.yyyy biçiminde yazdığı tarihi kontrol eder
      // ve programın içinde kullanılan yyyy-AA-gg biçimine çevirir

      // KULLANICI İÇİN: Tarihi gün.ay.yıl sırasıyla kabul eder.
      // Nokta, tire veya eğik çizgi kullanılabilir: 15.12.2026, 15-12-2026, 15/12/2026
      // Sıra karışıksa hata verir.
      public static String tarihKontrol(String metin) {
          if (metin == null || metin.trim().isEmpty()) {
              throw new IllegalArgumentException("Tarih boş olamaz.");
          }
          // tire ve eğik çizgiyi noktaya çevir
          metin = metin.trim().replace("-", ".").replace("/", ".");

          DateTimeFormatter gunAyYil = DateTimeFormatter.ofPattern("d.M.uuuu")
                  .withResolverStyle(ResolverStyle.STRICT);
          try {
              return LocalDate.parse(metin, gunAyYil).toString();
          } catch (DateTimeParseException e) {
              throw new IllegalArgumentException("Lütfen tarihi gün.ay.yıl sırasıyla doğru girin. Örnek: 15.12.2026");
          }
      }

      // DOSYA İÇİN: Dosyadaki tarihler 2026-12-15 biçiminde kayıtlı, onları kontrol eder.
      public static String dosyaTarihiKontrol(String metin) {
          if (metin == null) {
              throw new IllegalArgumentException("Dosyada tarih yok.");
          }
          try {
              return LocalDate.parse(metin.trim()).toString();
          } catch (DateTimeParseException e) {
              throw new IllegalArgumentException("Dosyadaki tarih bozuk.");
          }
      }


        public static int secimKontrol(String metin, int enKucuk, int enBuyuk){
            if (metin == null || metin.trim().isEmpty()) {
                throw new IllegalArgumentException("Seçim boş olamaz.");
            }
            int secim;
            try {
                secim = Integer.parseInt(metin.trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Lütfen bir sayı girin.");
            }
            if (secim < enKucuk || secim > enBuyuk) {
                throw new IllegalArgumentException(enKucuk + " ile " + enBuyuk + " arasında bir sayı girin.");
            }
            return secim;
        }

}


// isim.trim().isEmpty() boşluk karakterlerini temizler