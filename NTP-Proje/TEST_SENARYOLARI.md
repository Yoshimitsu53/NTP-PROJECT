# NTP Test Verisi – Test Senaryoları

## Başlamadan önce
- Bu arşiv test içindir. `veriler/` klasöründeki kayıtlar gerçek kullanıcı verisi değildir.
- Uygulamayı proje kök dizininden çalıştırın; program göreli `veriler/` yolunu kullanır.
- Her test grubundan önce başlangıç durumuna dönmek için bu arşivdeki `veriler/` klasörünü yeniden kopyalayın. Program bazı testlerde dosyaları değiştirir veya yedek oluşturur.
- Yükleyici bozuk bir satırla karşılaşınca yüklemeyi hata ile durdurabildiği için hatalı kayıtlar başlangıç dosyalarına bilerek eklenmemiştir. Hatalı kayıt testlerini kopya üzerinde yapın.

## Başlangıç veri seti

### Abonelikler (`veriler/abonelikler.txt`)
| ID | Tür | Ad | Dönem ücreti | Periyot | Aylık eşdeğer |
|---:|---|---|---:|---|---:|
| 1 | Dijital | Spotify Premium | 99 TL | Aylık | 99 TL |
| 2 | Dijital | Netflix Premium | 229 TL | Aylık | 229 TL |
| 3 | Spor | Fitness Salonu | 1.200 TL | Aylık | 1.200 TL |
| 4 | İnternet | Fiber Internet | 599 TL | Aylık | 599 TL |
| 5 | Telefon | Mobil Hat | 450 TL | Aylık | 450 TL |
| 6 | Dijital | Bulut Depolama Yillik | 1.199 TL | Yıllık | 99,9167 TL |
| 7 | Dijital | Antivirus Yillik | 799 TL | Yıllık | 66,5833 TL |
| 8 | Spor | Deneme Ucretsiz Uyelik | 0 TL | Aylık | 0 TL |

Toplam aylık eşdeğer abonelik gideri: **2.743,50 TL**. Bütçe: **2.000 TL**. Beklenen bütçe aşımı: **743,50 TL**.

### Ödeme geçmişi (`veriler/odemeler.txt`)
- 14 ödeme kaydı vardır.
- Aynı abonelikte birden fazla ay için kayıt (ID 1, 2, 3, 4, 5) bulunur.
- Yıllık abonelikler için dönemlik ödeme kayıtları (ID 6 ve 7) bulunur.
- ID 8 için ödeme yoktur.
- Toplam kayıtlı ödeme: **7.480,00 TL**.
- Abonelik ID 1 ödeme toplamı: **297,00 TL** (3 kayıt).
- Abonelik ID 2 ödeme toplamı: **687,00 TL** (3 kayıt).

## Uygulamada özellikle yapmanı istediğim testler

### A. Açılış ve veri yükleme
1. Programı aç. 8 aboneliğin ve 14 ödemenin hatasız yüklendiğini doğrula.
2. Abonelik listesindeki ID, tür, ad, ücret, tarih ve periyotları kontrol et.
3. Programı kapatıp tekrar aç. Kayıtların kaybolmadığını doğrula.
4. Olmayan bir abonelik ID'si ile ödeme geçmişi görüntülemeyi dene; uygulamanın kontrollü mesaj vermesini doğrula.

### B. Abonelik işlemleri
5. Yeni aylık abonelik ekle: `Oyun Servisi`, `149.90 TL`, geçerli tarih. Listeye eklendiğini ve kaydedildiğini doğrula.
6. Yeni yıllık abonelik ekle: `Yillik Uygulama`, `1200 TL`, yıllık periyot. Aylık eşdeğerinin 100 TL hesaplandığını kontrol et.
7. Ücretsiz aboneliği (ID 8) listele; sıfır ücretin kabul edildiğini doğrula.
8. Var olan bir aboneliği sil. İlgili aboneliğin listeden ve ona bağlı ödeme geçmişinin ödeme dosyasından kaldırıldığını doğrula. Önce ID 1 üzerinde dene.
9. Olmayan ID ile silme yap; uygulamanın çökmediğini ve doğru uyarı verdiğini kontrol et.

### C. Ödeme işlemleri
10. ID 1 için yeni bir ödeme kaydet; ödeme geçmişinde kayıt ve toplamın güncellendiğini doğrula.
11. ID 8 için pozitif tutarlı ödeme kaydet; daha önce ödeme olmayan abonelikte geçmişin oluştuğunu doğrula.
12. Tüm ödemeleri listele; tarih sıralamasını kontrol et.
13. ID 1 geçmişinin 3 kayıt ve 297 TL olduğunu; ID 2 geçmişinin 3 kayıt ve 687 TL olduğunu doğrula.
14. Programı kapatıp aç; eklediğin ödemenin kalıcı olduğunu doğrula.

### D. Bütçe, analiz ve rapor
15. Tasarruf/gider analizini çalıştır. Aylık eşdeğer giderin 2.743,50 TL ve bütçe aşımının 743,50 TL olduğunu doğrula.
16. Bütçeyi 2.743,50 TL yapıp tekrar analiz et; sınırda olma durumunda bütçe aşımı göstermemeli.
17. Bütçeyi 3.000 TL yap; bütçe altında kalma durumunu doğrula.
18. Yıllık aboneliklerin aylık eşdeğer üzerinden hesaba katıldığını doğrula (1.199/12 ve 799/12).
19. Raporu oluştur; abonelik sayısı, dönemler, ödeme geçmişi, bütçe ve toplam giderlerin birbiriyle tutarlı olduğunu kontrol et.

### E. Girdi doğrulama – aşağıdaki hatalı girdileri menüden tek tek dene
20. Abonelik adı: boş, yalnızca boşluk, yalnızca rakam, `;` içeren ad.
21. Ücret: boş, `abc`, `-1`, `NaN`, `Infinity`, aşırı büyük sayı ve `0`.
22. Tarih: `31.02.2026`, `29.02.2025`, `32.01.2026`, yanlış biçim; ayrıca `29.02.2024` geçerli artık gün örneği.
23. Menü seçimi: boş, harf, ondalıklı sayı, izin verilen aralığın altı ve üstü.
24. Ödeme tutarı: boş, harf, negatif, sıfır, `NaN`, `Infinity`; ardından pozitif ve ondalıklı geçerli değer.

### F. Dosya dayanıklılığı (yalnızca kopya üzerinde)
25. `abonelikler.txt` kopyasında bir satırı eksik alanlı yap; açılışta kontrollü depolama hatası beklenir.
26. Abonelik dosyasında türü `BILINMEYEN` yap; geçersiz türün reddedildiğini doğrula.
27. Periyodu `3` yap; yalnızca 1 ve 12 kabul edilmelidir.
28. ID'yi sıfır/negatif veya sayı olmayan değer yap; kayıt reddedilmelidir.
29. Fiyatı negatif, `NaN` veya sayı olmayan değer yap; kayıt reddedilmelidir.
30. Tarihi `2026-02-30` yap; kayıt reddedilmelidir.
31. `odemeler.txt` içinde var olmayan abonelik ID'si, negatif/sıfır tutar, `NaN`, hatalı tarih ve eksik/fazla alan dene; bozuk ödeme kaydının yüklemeyi durdurduğunu kontrollü biçimde doğrula.
32. Dosyayı geçici olarak yeniden adlandırıp programı aç; eksik dosya davranışını kontrol et. Testten sonra dosyayı geri koy.

### G. Yedekleme ve kurtarma
33. Program içinde yedek oluştur; yedek dosyasının oluştuğunu kontrol et.
34. Birkaç veri değişikliği yapıp yeni yedek oluştur; önceki yedeğin korunup korunmadığını kontrol et.
35. Uygulamanın kurtarma seçeneğiyle önceki yedeğe dön; abonelik, ödeme ve ayar dosyalarının birlikte eski hâle geldiğini doğrula.
36. Yedek kopyasında içerik değiştirerek doğrulama/bozulma kontrolünü dene; bozuk yedeğin reddedildiğini doğrula.
37. Yedek sayısı sınırını aşacak kadar yedek oluştur; saklama politikasının eski yedekleri beklenen şekilde temizlediğini kontrol et.

## Test sonrası
- Testler tamamlandığında gerçek verilerle çalışmaya dönmeden önce kendi gerçek `veriler/` klasörünü geri yükle.
- Hatalı dosya senaryoları uygulama tarafından reddedilirse beklenen sonuçtur; bu senaryolarda uygulamanın kapanma/çökme davranışını ve hata mesajını ayrıca not et.
- Bir test beklenenden farklı sonuç verirse menü adımı, girilen değer, beklenen sonuç ve görülen sonucu kaydet.
