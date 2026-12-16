# Abonelik Takip Sistemi

Nesne Tabanlı Programlama dönem projesi – 5 kişilik Java ekip projesi.

## Proje özellikleri

- Abonelik ekleme, silme ve listeleme
- Aylık ve yıllık ödeme periyodu desteği
- Aylık eşdeğer maliyet ve yıllık gider hesaplamaları
- Bütçe ve harcama analizi
- Abonelik, ödeme geçmişi ve bütçe raporlaması
- Ödeme kaydı ekleme, tüm ödemeleri listeleme ve abonelik bazında geçmiş görüntüleme
- Ödeme kayıtlarının toplam tutar/adet özeti ve dosyaya kalıcı kaydı
- Dosya tabanlı veri saklama
- SHA-256 ile doğrulanan, sürümlü yedekleme ve kurtarma

## Çalıştırma

1. Projeyi IntelliJ IDEA ile açın.
2. `src` klasörünü kaynak klasörü olarak tanımlı tutun.
3. `Main.java` dosyasını çalıştırın.
4. Programın çalışma dizininde `veriler/` klasörü oluşturulur. Yedekler `yedekler/` klasöründe saklanır.

## Yedekleme davranışı

- Her başarılı veri kaydından sonra yeni bir yedek sürümü oluşturulur.
- Önceki yedekler üzerine yazılmaz; en yeni 10 sürüm tutulur.
- Ana veri dosyalarındaki elle değişiklikler SHA-256 özetiyle algılanır.
- Veri dosyaları eksik veya değiştirilmişse ve geçerli yedek varsa açılışta kurtarma seçeneği sunulur.
- Geri yükleme sonrasında program yeniden başlatılmalıdır.
- Ayrıntılı senaryolar için `YEDEKLEME_TEST_NOTLARI.md` dosyasına bakın.

## Raporlama

Raporlama özellikleri ve test senaryoları için `RAPORLAMA_TEST_NOTLARI.md` dosyasına bakın.

## Ödeme işlemleri

Ana menüdeki **Ödeme İşlemleri** bölümünden bir aboneliğe ödeme kaydı eklenebilir, tüm ödeme kayıtları tarihe göre listelenebilir, abonelik bazında ödeme geçmişi görüntülenebilir ve toplam ödeme özeti alınabilir. Ödeme kayıtları `veriler/odemeler.txt` dosyasında abonelik ID'si, tutar ve ISO tarih biçiminde saklanır. Bir abonelik silindiğinde ona bağlı ödeme geçmişi kayıtları da tutarlılığı korumak için birlikte silinir. Her başarılı ödeme kaydından sonra ana menünün kayıt ve yedekleme akışı çalışır.

## Storage package (English naming)

The `storage` package uses English file and class names:

| Previous name | Current name |
|---|---|
| `AbonelikDepolama` | `SubscriptionStorage` |
| `OdemeDepolama` | `PaymentStorage` |
| `AyarDepolama` | `SettingsStorage` |
| `YedeklemeDepolama` | `BackupStorage` |
| `DosyaDepolama` | `FileStorage` |
| `Depolanabilir` | `Storable` |
| `DepolamaHatasi` | `StorageException` |
| `GirdiDogrulayici` | `InputValidator` |
| `GuvenliGirdiOkuyucu` | `SafeInputReader` |

All Java references and imports were updated to match these names. The `storage` package path and the existing data-file formats remain unchanged.
