
package storage;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.math.BigDecimal;

public class InputValidator {

    // KULLANICI İÇİN: İsim kontrolü
    public static String isimKontrol(String isim) {

        if (isim == null || isim.trim().isEmpty()) {
            throw new IllegalArgumentException("İsim boş olamaz.");
        }

        isim = isim.trim();

        if (isim.contains(";")) {
            throw new IllegalArgumentException(
                    "İsimde ; karakteri kullanılamaz."
            );
        }

        boolean harfVar = false;

        for (int i = 0; i < isim.length(); i++) {
            if (Character.isLetter(isim.charAt(i))) {
                harfVar = true;
                break;
            }
        }

        if (!harfVar) {
            throw new IllegalArgumentException(
                    "İsimde en az bir harf olmalı."
            );
        }

        return isim;
    }


    // KULLANICI İÇİN: Fiyat kontrolü
    public static double fiyatKontrol(String metin) {

        if (metin == null || metin.trim().isEmpty()) {
            throw new IllegalArgumentException("Fiyat boş olamaz.");
        }

        metin = metin.trim().replace(",", ".");

        BigDecimal fiyat;

        try {
            fiyat = new BigDecimal(metin);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Fiyat geçerli bir sayı olmalı. Örnek: 199.99"
            );
        }

        if (fiyat.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Fiyat 0'dan küçük olamaz."
            );
        }

        double sonuc = fiyat.doubleValue();

        if (!Double.isFinite(sonuc)) {
            throw new IllegalArgumentException(
                    "Girilen fiyat çok büyük."
            );
        }

        if (fiyat.compareTo(BigDecimal.ZERO) > 0 && sonuc == 0.0) {
            throw new IllegalArgumentException(
                    "Girilen fiyat çok küçük."
            );
        }

        return sonuc;
    }


    // KULLANICI İÇİN: Tarih kontrolü
    // Kabul edilen örnekler: 15.12.2026, 15-12-2026, 15/12/2026
    // Dönen biçim: yyyy-AA-gg

    public static String tarihKontrol(String metin) {

        if (metin == null || metin.trim().isEmpty()) {
            throw new IllegalArgumentException("Tarih boş olamaz.");
        }

        metin = metin.trim()
                .replace("-", ".")
                .replace("/", ".");

        DateTimeFormatter gunAyYil =
                DateTimeFormatter.ofPattern("d.M.uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        try {
            return LocalDate.parse(metin, gunAyYil).toString();

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Lütfen tarihi gün.ay.yıl sırasıyla doğru girin. "
                    + "Örnek: 15.12.2026"
            );
        }
    }


    // DOSYA İÇİN: ISO tarih kontrolü
    // Beklenen biçim: yyyy-AA-gg

    public static String dosyaTarihiKontrol(String metin) {

        if (metin == null || metin.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Dosyada tarih yok."
            );
        }

        try {
            return LocalDate.parse(metin.trim()).toString();

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Dosyadaki tarih bozuk."
            );
        }
    }


    // KULLANICI İÇİN: Menü seçimi kontrolü

    public static int secimKontrol(
            String metin,
            int enKucuk,
            int enBuyuk
    ) {

        if (metin == null || metin.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Seçim boş olamaz."
            );
        }

        if (enKucuk > enBuyuk) {
            throw new IllegalArgumentException(
                    "Geçersiz seçim aralığı."
            );
        }

        int secim;

        try {
            secim = Integer.parseInt(metin.trim());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Lütfen geçerli bir tam sayı girin."
            );
        }

        if (secim < enKucuk || secim > enBuyuk) {
            throw new IllegalArgumentException(
                    enKucuk + " ile " + enBuyuk
                    + " arasında bir sayı girin."
            );
        }

        return secim;
    }
}
