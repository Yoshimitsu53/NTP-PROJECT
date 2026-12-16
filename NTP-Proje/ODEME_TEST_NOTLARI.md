# Ödeme Modülü Test Notları

## Güncellenen özellikler
- Ana menüye `Ödeme İşlemleri` seçeneği eklendi.
- Yeni ödeme kaydı: abonelik ID'si, pozitif ödeme tutarı ve geçerli ödeme tarihi alınır.
- Tüm ödemeler tarih sırasıyla listelenir.
- Abonelik ID'sine göre ödeme geçmişi ve o aboneliğe ait toplam gösterilir.
- Genel ödeme adedi ve toplam ödenen tutar gösterilir.
- Ödemeler `veriler/odemeler.txt` dosyasına `abonelikId;tutar;yyyy-MM-dd` biçiminde kaydedilir.
- Abonelik silinince ona bağlı ödeme kayıtları da silinir; böylece yükleme sırasında sahipsiz ödeme kaydı kalmaz.
- Her başarılı ödeme eklemesinden sonra mevcut merkezi kayıt ve yedekleme akışı çalışır.

## Otomatik entegrasyon testleri

| Test | Beklenen sonuç | Sonuç |
|---|---|---|
| Geçerli ödeme oluşturma | Ödeme listeye eklenir | BAŞARILI |
| Sıfır tutarlı ödeme | `IllegalArgumentException` | BAŞARILI |
| NaN tutarlı ödeme | `IllegalArgumentException` | BAŞARILI |
| Abonelik bazında filtreleme | Yalnızca ilgili aboneliğin ödemeleri döner | BAŞARILI |
| Toplam ödeme hesabı | 100 + 110 + 1.200 = 1.410 TL | BAŞARILI |
| Dosyaya kaydetme ve yeniden yükleme | 3 kayıt ve 1.410 TL toplam korunur | BAŞARILI |
| Abonelik silme temizliği | İlgili aboneliğe ait 2 ödeme kaldırılır | BAŞARILI |

## Uçtan uca menü testi

- Uygulama mevcut abonelik ve bütçe verileriyle başlatıldı.
- Ana menüden Ödeme İşlemleri açıldı.
- Spotify aboneliğine 99 TL tutarında 17.12.2026 tarihli ödeme eklendi.
- Kayıt ve yedekleme akışının başarılı olduğu doğrulandı.
- `veriler/odemeler.txt` içinde `1;99.0;2026-12-17` satırı oluştu.
- Ödeme menüsünden ana menüye, ardından uygulamadan çıkış başarılı oldu.

## Derleme

Tüm Java kaynakları `javac -encoding UTF-8` ile derlendi. Derleme başarılıdır. `-Xlint:all` ile görülen uyarılar projedeki mevcut diğer sınıflardaki `this-escape` ve `serialVersionUID` uyarılarıdır; derlemeyi engellemez.
