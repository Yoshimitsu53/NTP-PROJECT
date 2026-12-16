# Test verisi açıklaması

Bu sürüm, `NTP-ödeme-Tamamlandı` projesinin kaynak kodunu değiştirmeden yalnızca test verilerini ve test dokümantasyonunu ekler/günceller.

- `veriler/abonelikler.txt`: 4 abonelik türünü, aylık/yıllık periyodu, sıfır ücret sınırını, birden çok kaydı ve bütçe aşımı durumunu kapsar.
- `veriler/odemeler.txt`: birden fazla ödeme geçmişini, farklı tarihlerde ödemeleri, yıllık ödeme kayıtlarını ve ödemesi olmayan aboneliği kapsar.
- `veriler/ayarlar.txt`: 2.000 TL bütçe ile başlangıçta bütçe aşımı oluşturur.
- Bozuk kayıtlar başlangıç dosyalarına konulmamıştır; çünkü uygulamanın dosya yükleme davranışı bozuk satırda hata verir ve diğer senaryoları başlatmayı engeller. Bunlar `TEST_SENARYOLARI.md` içinde kopya dosyada denenmek üzere listelenmiştir.

## Dosya biçimleri
- Abonelik: `TUR;ID;AD;FIYAT;yyyy-AA-gg;PERIYOT_AY`
- Ödeme: `ABONELIK_ID;TUTAR;yyyy-AA-gg`
- Ayar: `butce=DEGER`

Tarih alanları ISO `yyyy-AA-gg` biçimindedir. Abonelik periyotları yalnızca `1` (aylık) ve `12` (yıllık) olabilir.
