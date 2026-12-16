# Yedekleme Sistemi – Güncelleme ve Test Notları

## Yapılan düzeltmeler

**Önceden ertelenen iki kurtarma problemi giderildi:** son kayıt artık yedekleniyor ve ana veri dosyalarının tamamı silindiğinde durum ilk kurulum olarak algılanmıyor. Ayrıca dosya içeriğinden satır silinmesi de bütünlük kontrolüyle algılanıyor.

1. **Yedekler artık birbirinin üzerine yazılmaz.** Her başarılı kayıt sonrasında `yedekler/` altında tarih-saat bilgisi taşıyan ayrı bir yedek klasörü oluşturulur.
2. **Yedekleme sırası düzeltildi.** Önce abonelik, ödeme ve ayar dosyaları kaydedilir; üçü de başarıyla yazıldıktan sonra yeni yedek alınır. Kayıt yarıda kalırsa önceki yedek sürümleri korunur.
3. **Ana veri dosyalarının bütünlüğü izlenir.** `veriler/.veri.sha256` dosyası son başarılı kayıt anındaki üç veri dosyasının SHA-256 özetlerini tutar. Ana dosyalardan birinin içeriği elle değiştirilirse veya satır silinirse uygulama bunu açılışta algılar ve kurtarma seçeneği sunar.
4. **Eksik dosya durumları ayrıştırılır.** İlk kurulumda hiçbir veri dosyası yoksa uygulama normal açılır. Önceden yedek bulunmasına rağmen tüm ana veri dosyaları silinmişse kurtarma seçeneği sunulur. Dosyaların yalnızca bir kısmı eksikse bu da hata kabul edilir.
5. **En yeni sağlam yedek geri yüklenir.** En yeni yedek bozuksa bir önceki geçerli yedek denenir. Hiçbir yedek doğrulanamıyorsa geri yükleme yapılmaz.
6. **Yedek sayısı sınırlandırılır.** En yeni 10 sürümlü yedek tutulur; daha eski sürümlü klasörler temizlenir.
7. **Eski yedek biçimi korunur.** Önceki sürümlerin `yedekler/` kök dizininde tuttuğu `yedek.sha256` ve üç veri dosyasından oluşan tek klasörlü yedek biçimi okunabilir.
8. Geri yükleme tamamlandığında ana veri dosyalarının bütünlük özeti yeniden oluşturulur. Uygulama, bellekte kısmen yüklenmiş veri kalmaması için kullanıcıdan yeniden başlatma ister.

## Testler

Ayrı geçici klasörlerde Java test programıyla aşağıdaki senaryolar çalıştırıldı:

| Senaryo | Sonuç |
|---|---|
| İlk kurulumda veri ve yedek bulunmaması | Başarılı |
| İlk kayıt sonrası yedek oluşturulması | Başarılı |
| İkinci kayıt sonrası önceki yedeğin korunması | Başarılı |
| Ana abonelik dosyasından kayıt/satır silinmesinin checksum ile algılanması | Başarılı |
| Son kayda ait yedeğin geri yüklenmesi | Başarılı |
| Üç ana veri dosyasının tamamının silinmesinin algılanması | Başarılı |
| En yeni yedek bozulduğunda önceki sağlam yedeğe dönülmesi | Başarılı |
| Ana veri dosyalarının yalnızca bir kısmının bulunması | Başarılı |
| En fazla 10 sürümlü yedek tutulması | Başarılı |
| Eski tek-klasörlü yedek biçiminin doğrulanıp geri yüklenmesi | Başarılı |
| Geri yükleme sonrasında ana veri bütünlük özetinin yenilenmesi | Başarılı |
| ConsoleMenu üzerinden iki abonelik kaydedilmesi ve iki ayrı yedek oluşması | Başarılı |
| Ana abonelik dosyasından bir kayıt silinince açılışta kurtarma sorulması | Başarılı |
| Kurtarma sonrası yeniden başlatmada iki aboneliğin de yüklenmesi | Başarılı |
| Tüm Java kaynaklarının derlenmesi | Başarılı |

## Uygulama açılışında kurtarma akışı

- Ana veri dosyaları eksik, değiştirilmiş veya bozuk algılanırsa uygulama geçerli yedekleri kontrol eder.
- Geçerli yedek varsa kullanıcıya geri yükleme sorulur.
- Kullanıcı onaylarsa en yeni doğrulanmış yedek geri yüklenir.
- Geri yükleme sonrasında uygulama kapatılır; kullanıcı programı yeniden başlatmalıdır.
- İlk kurulumda henüz yedek yokken veri dosyalarının bulunmaması hata değildir.

## Sınırlar

- SHA-256 kontrolü dosyanın son başarılı kayıt sonrasında değişip değişmediğini tespit eder; dosyanın neden değiştiğini belirlemez.
- Yedekler aynı bilgisayardaki `yedekler/` klasöründe tutulur. Diskin tamamen bozulmasına karşı harici disk veya bulut yedeği değildir.
- Geri yükleme sırasında dosyalar geçici klasöre kopyalanır, ardından ana dosyalar değiştirilir. İşletim sistemi/disk arızası gibi süreç dışı kesintilere karşı tam bir veritabanı transaction garantisi verilmez.
- Otomatik testler geçmiştir; son olarak kullanıcının kendi IntelliJ IDEA ortamında ekleme, düzenleme/silme, bozuk dosya ve kurtarma akışlarını doğrulaması gerekir.
