# Abonelik Takip Sistemi 

## 1. Proje Hakkında

Abonelik Yönetim Sistemi, kullanıcıların sahip oldukları abonelikleri tek bir platform üzerinden yönetmelerini, abonelik giderlerini takip etmelerini ve bütçelerini kontrol etmelerini sağlamak amacıyla Java programlama dili kullanılarak geliştirilmiş konsol tabanlı bir uygulamadır.

Günümüzde dijital platformlar, spor salonları, internet hizmetleri ve telefon operatörleri gibi farklı alanlarda çok sayıda abonelik kullanılmaktadır. Bu aboneliklerin ayrı ayrı takip edilmesi, toplam harcamaların hesaplanmasını ve bütçenin kontrol edilmesini zorlaştırabilmektedir.

Bu proje, farklı abonelik türlerini ortak bir sistem altında toplayarak kullanıcının aboneliklerini düzenli biçimde takip etmesini ve finansal durumunu değerlendirmesini amaçlamaktadır.

Uygulama; nesne yönelimli programlama prensipleri, sınıf yapıları, veri saklama mekanizmaları ve analiz işlemleri kullanılarak geliştirilmiştir.

## 2. Projenin Amacı ve Kapsamı

Projenin temel amacı, kullanıcıların abonelik bilgilerini yönetebileceği ve aboneliklerden kaynaklanan harcamalarını analiz edebileceği bir sistem oluşturmaktır.

Projenin temel kapsamı şunlardır:

- Yeni abonelik oluşturma.
- Mevcut abonelikleri silme.
- Kayıtlı abonelikleri listeleme.
- Farklı abonelik türlerini yönetme.
- Ödeme işlemlerini takip etme.
- Aylık harcamaları hesaplama.
- Bütçe takibi gerçekleştirme.
- Tasarruf analizi yapma.
- Harcama raporu oluşturma.
- Verileri dosyalara kaydetme ve yeniden yükleme.

## 3. Kullanılan Teknolojiler

| Teknoloji / Yapı | Kullanım amacı |
|---|---|
| Java | Uygulamanın geliştirilmesi |
| Nesne Yönelimli Programlama | Sınıflar ve nesneler aracılığıyla modüler yapı oluşturulması |
| Dosya İşlemleri | Verilerin kalıcı olarak saklanması |
| Konsol Arayüzü | Kullanıcı ile etkileşim kurulması |
| Git ve GitHub | Kaynak kodunun sürüm kontrolü ve ekip çalışması |

## 4. Sistem Mimarisi ve Paket Yapısı

Proje, farklı sorumluluklara sahip paketler ve sınıflar üzerinden düzenlenmiştir.

### 4.1. subscription Paketi

Abonelik sisteminin temel yapısını oluşturur.

Bu pakette yer alan sınıflar:

- **Subscription:** Tüm abonelik türlerinin ortak özelliklerini tanımlayan temel soyut sınıftır.
- **DigitalSubscription:** Dijital hizmet aboneliklerini temsil eder.
- **GymSubscription:** Spor salonu aboneliklerini temsil eder.
- **InternetSubscription:** İnternet hizmeti aboneliklerini temsil eder.
- **PhoneSubscription:** Telefon aboneliklerini temsil eder.
- **SubscriptionService:** Aboneliklerin yönetilmesiyle ilgili işlemleri gerçekleştirir.

Subscription sınıfında aboneliklerin kimlik numarası, adı, fiyatı ve tarihi gibi ortak bilgiler tutulur. Abonelik kimlik numarası otomatik olarak oluşturulur ve her aboneliğin kendine ait bir kimliği bulunur.

### 4.2. ConsoleMenu Paketi

Kullanıcı ile sistem arasındaki etkileşimi sağlayan konsol menüsünü içerir.

**ConsoleMenu** sınıfı, kullanıcının menü üzerinden abonelik ve analiz işlemlerini gerçekleştirmesini sağlar.

Menü seçenekleri:

1. Abonelik ekleme
2. Abonelik silme
3. Abonelikleri listeleme
4. Tasarruf analizi
5. Rapor hazırlama
0. Programdan çıkış

Menü, kullanıcının seçimine göre ilgili servis ve analiz sınıflarını çağırır.

### 4.3. payment Paketi

Ödeme işlemlerinin yönetilmesinden sorumludur.

- **PaymentService:** Ödeme işlemlerinin yürütülmesini sağlayan sınıftır.

### 4.4. analysis Paketi

Abonelik harcamalarının analiz edilmesini ve tasarruf değerlendirmelerinin yapılmasını sağlar.

- **Budget:** Kullanıcının bütçe bilgilerini temsil eder.
- **ExpenseAnalyzer:** Aboneliklerden kaynaklanan harcamaları analiz eder.
- **SavingsAnalyzer:** Harcama analizlerinden yararlanarak tasarruf değerlendirmesi yapar.

Bu paket sayesinde kullanıcının toplam harcamaları ile belirlediği bütçe karşılaştırılabilir.

### 4.5. storage Paketi

Uygulamadaki verilerin kalıcı olarak saklanmasını ve tekrar kullanılmasını sağlar.

Bu pakette kullanılan yapılar:

- **AbonelikDepolama:** Abonelik bilgilerinin dosyaya kaydedilmesi ve dosyadan yüklenmesi işlemlerini gerçekleştirir.
- **OdemeDepolama:** Ödeme bilgilerinin saklanmasını sağlar.
- **AyarDepolama:** Bütçe gibi uygulama ayarlarının saklanmasını sağlar.
- **GuvenliGirdiOkuyucu:** Kullanıcıdan alınan verilerin kontrollü biçimde okunmasını sağlar.
- **GirdiDogrulayici:** Kullanıcı girdilerinin doğrulanmasına yardımcı olur.
- **DepolamaHatasi:** Veri saklama işlemlerinde oluşabilecek hataların yönetilmesi için kullanılır.

## 5. Sistemin Temel Özellikleri

### 5.1. Abonelik Ekleme

Kullanıcı, sistem üzerinden yeni abonelik oluşturabilir. Aboneliğin adı, fiyatı ve tarih bilgileri alınarak ilgili abonelik nesnesi oluşturulur.

Oluşturulan abonelik, abonelik yönetim servisi aracılığıyla sisteme eklenir.

### 5.2. Abonelik Silme

Kullanıcı, daha önce oluşturduğu aboneliklerden birini sistemden silebilir. Silme işlemi abonelik yönetim servisi üzerinden gerçekleştirilir.

### 5.3. Abonelikleri Listeleme

Sistemde kayıtlı olan abonelikler kullanıcıya listelenir. Böylece kullanıcı aktif olarak takip ettiği abonelikleri ve bunlara ait bilgileri görüntüleyebilir.

### 5.4. Ödeme Yönetimi

Ödeme işlemleri PaymentService sınıfı üzerinden yürütülür. Ödeme verileri, depolama mekanizması aracılığıyla kalıcı olarak saklanabilir.

### 5.5. Harcama Analizi

ExpenseAnalyzer sınıfı, aboneliklerden kaynaklanan harcamaları değerlendirir.

Bu analiz sayesinde kullanıcının aylık toplam abonelik gideri hesaplanabilir.

### 5.6. Tasarruf Analizi

SavingsAnalyzer sınıfı, harcama analizinden elde edilen verileri kullanarak tasarruf değerlendirmesi gerçekleştirir.

### 5.7. Bütçe Takibi

Kullanıcıya ait bütçe bilgisi sistemde saklanır. Harcamalar ile belirlenen bütçe karşılaştırılarak bütçenin aşılıp aşılmadığı hesaplanabilir.

### 5.8. Rapor Hazırlama

Raporlama özelliği, kullanıcının abonelik harcamalarını toplu olarak değerlendirmesini sağlar.

Mevcut uygulamada aylık harcama, tahmini yıllık harcama, aylık bütçe ve bütçe aşımı gibi bilgilerin raporlandığı doğrulanmıştır.

## 6. Veri Saklama ve Güvenlik

Uygulama, verilerin program kapatıldığında kaybolmasını önlemek amacıyla dosya tabanlı veri saklama mekanizması kullanmaktadır.

Abonelik, ödeme ve ayar bilgileri ayrı depolama yapıları üzerinden yönetilir.

Kullanılan dosyalar:

- `abonelikler.txt`
- `odemeler.txt`

Bütçe gibi ayar bilgileri de ilgili ayar depolama mekanizması üzerinden saklanır.

Program yeniden başlatıldığında daha önce kaydedilmiş veriler dosyalardan okunarak sisteme yüklenir.

Ayrıca abonelik kimlik numaralarının program yeniden başlatıldığında çakışmaması için kayıtlı kimliklerin korunmasına yönelik düzenleme yapılmıştır.

Kullanıcı girdilerinin kontrollü alınması ve doğrulanması için GuvenliGirdiOkuyucu ve GirdiDogrulayici yapılarından yararlanılır.

## 7. Nesne Yönelimli Programlama Prensipleri

Projenin geliştirilmesinde nesne yönelimli programlamanın temel prensiplerinden yararlanılmıştır.

### 7.1. Kapsülleme (Encapsulation)

Sınıflara ait verilerin kontrollü biçimde yönetilmesi amaçlanmıştır. Subscription sınıfındaki özel alanlar ve erişim metotları bu yaklaşımın örneklerindendir.

### 7.2. Kalıtım (Inheritance)

Farklı abonelik türleri, ortak özellikleri Subscription sınıfından alacak şekilde tasarlanmıştır.

Bu sayede ortak abonelik bilgileri tekrar tekrar tanımlanmadan farklı abonelik türleri oluşturulabilir.

### 7.3. Soyutlama (Abstraction)

Subscription sınıfı soyut bir temel sınıf olarak kullanılarak abonelik türlerinin ortak yapısı tanımlanmıştır.

### 7.4. Çok Biçimlilik (Polymorphism)

Farklı abonelik türlerinin ortak Subscription yapısı üzerinden ele alınabilmesi, çok biçimlilik yaklaşımına temel oluşturur.

## 8. Örnek Kullanım ve Rapor Çıktısı

Uygulamanın raporlama özelliği test edilirken aşağıdaki örnek değerler elde edilmiştir:

| Rapor bilgisi | Örnek sonuç |
|---|---:|
| Toplam aylık harcama | 2.197,00 TL |
| Tahmini yıllık harcama | 26.364,00 TL |
| Aylık bütçe | 1.500,00 TL |
| Bütçe aşımı | 697,00 TL |

Bu örnekte kullanıcının aylık abonelik gideri belirlenen bütçeyi 697 TL aşmaktadır.

Yıllık harcama tahmini, aylık toplam harcamanın 12 ile çarpılmasıyla elde edilmektedir.

## 9. Test ve Kontrol Süreci

Projenin geliştirilmesi sırasında temel işlemler manuel olarak kontrol edilmiştir.

Kontrol edilen işlemler arasında:

- Abonelik ekleme.
- Abonelik silme.
- Abonelik listeleme.
- Verilerin dosyaya kaydedilmesi.
- Program yeniden başlatıldığında verilerin yüklenmesi.
- Abonelik kimlik numaralarının korunması.
- Harcama ve bütçe hesaplamaları.
- Rapor çıktısının kontrol edilmesi.

Yapılan manuel denemelerde bu işlemlerin çalıştığı gözlemlenmiştir.

Bu bölüm, otomatik test altyapısının bulunduğu anlamına gelmez; doğrulanmış olan manuel kontrolleri açıklar.

## 10. Kurulum ve Çalıştırma

Projenin çalıştırılabilmesi için Java geliştirme ortamının kurulu olması gerekir.

Genel çalıştırma adımları:

1. Proje dosyaları bilgisayara indirilir veya GitHub üzerinden klonlanır.
2. Proje bir Java IDE'sinde açılır.
3. Gerekli kaynak kodları derlenir.
4. Uygulamanın başlangıç sınıfı çalıştırılır.
5. Konsol menüsü üzerinden işlemler gerçekleştirilir.

**Not:** Başlangıç sınıfının adı, kullanılan JDK sürümü ve kesin derleme/çalıştırma komutları kaynak kodu incelendikten sonra bu bölüme eklenmelidir.

## 11. Geliştirilebilir Alanlar

Projenin mevcut özellikleri korunarak aşağıdaki geliştirmeler gerçekleştirilebilir:

- Daha ayrıntılı aylık ve yıllık harcama raporları.
- Abonelik türlerine göre harcama dağılımı.
- Bütçe kullanım yüzdesinin gösterilmesi.
- Farklı dönemler arasında harcama karşılaştırması.
- Daha kapsamlı raporlama çıktıları.
- Proje için otomatik testlerin eklenmesi.
- Kullanıcı arayüzünün geliştirilmesi.

## 12. Sonuç

Abonelik Yönetim Sistemi, farklı abonelik türlerinin tek bir yapı altında yönetilmesini, ödeme ve harcama bilgilerinin takip edilmesini ve kullanıcının bütçesini değerlendirmesini sağlayan Java tabanlı bir uygulamadır.

Proje geliştirme sürecinde nesne yönelimli programlama prensipleri, paket yapısı, dosya tabanlı veri saklama ve analiz mekanizmalarından yararlanılmıştır.

Sistem, kullanıcıların abonelik giderlerini daha düzenli takip etmelerine ve bütçe yönetimi konusunda bilinçli değerlendirmeler yapmalarına yardımcı olmayı hedeflemektedir.
