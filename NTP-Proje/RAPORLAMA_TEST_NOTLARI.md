# Raporlama Modülü – Test Notları

## Kapsam
- Genel abonelik sayısı
- Aylık eşdeğer ve yıllık tahmini toplam gider
- Abonelik başına ortalama aylık maliyet
- En yüksek ve en düşük aylık eşdeğer maliyetli abonelik
- Aylık/yıllık ödeme periyodu adet ve dönem tutarları
- Abonelik türüne göre adet, aylık/yıllık eşdeğer gider ve toplam harcama payı
- Kayıtlı ödeme sayısı, toplamı ve ödeme detayları
- Bütçe, kalan/aşılan tutar ve bütçe kullanım oranı
- Boş abonelik listesi ve bütçe sıfır durumları

## Uygulanan testler

### 1. Mevcut örnek veri
- Spotify: 99 TL/ay
- GYM: 1.999 TL/ay
- Netflix: 99 TL/ay
- Bütçe: 1.500 TL/ay

Beklenen ve gözlenen:
- Abonelik sayısı: 3
- Aylık eşdeğer toplam: 2.197 TL
- Yıllık tahmini toplam: 26.364 TL
- Bütçe aşımı: 697 TL
- Bütçe kullanım oranı: %146,47
- Dijital kategori: 198 TL/ay (%9,01)
- Spor salonu kategorisi: 1.999 TL/ay (%90,99)

### 2. Karışık aylık/yıllık abonelikler
- Netflix: 100 TL/ay
- Spor salonu: 1.200 TL/yıl
- Bütçe: 150 TL/ay

Beklenen ve gözlenen:
- Abonelik sayısı: 2
- Aylık eşdeğer toplam: 200 TL
- Yıllık tahmini toplam: 2.400 TL
- Aylık ödeme yapan: 1 abonelik, dönem toplamı 100 TL
- Yıllık ödeme yapan: 1 abonelik, dönem toplamı 1.200 TL
- Her iki kategorinin aylık eşdeğer gideri 100 TL, harcama payı %50
- Bütçe aşımı: 50 TL
- Bütçe kullanım oranı: %133,33

### 3. Boş abonelik listesi
- Abonelik sayısı 0 iken rapor oluşturuldu.
- Sıfıra bölme veya null kaynaklı hata oluşmadı.
- Toplam giderler 0 TL gösterildi.
- Boş liste mesajı gösterildi.
- 0 TL bütçede kullanım oranı %0,00 gösterildi.

## Derleme
Kaynak kodlar `javac -encoding UTF-8` ile derlendi. `-Xlint:all` ile görülen uyarılar raporlama değişikliğinden önce de mevcut olan diğer sınıflardaki uyarılardır; derlemeyi engellemez.

## Not
Testler izole kopyalar üzerinde çalıştırılmıştır. Projedeki `veriler` dosyaları test sırasında değiştirilmemiştir. Gerçek ödeme kaydı içeren senaryo, uygulamada ödeme oluşturma akışı mevcut olmadığı için ayrıca doğrulanmalıdır.
