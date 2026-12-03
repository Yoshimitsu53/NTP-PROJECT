
package ConsoleMenu;

import storage.GuvenliGirdiOkuyucu;

import subscription.SubscriptionService;
import subscription.DigitalSubscription;
import subscription.GymSubscription;
import subscription.InternetSubscription;
import subscription.PhoneSubscription;
import subscription.Subscription;
import storage.GirdiDogrulayici;
import storage.DepolamaHatasi;
import analysis.Budget;
import analysis.ExpenseAnalyzer;
import analysis.SavingsAnalyzer;

import payment.PaymentService;
import storage.AbonelikDepolama;
import storage.OdemeDepolama;
import storage.AyarDepolama;

public class ConsoleMenu {

    private SubscriptionService servis;

    public ConsoleMenu(SubscriptionService servis) {
        this.servis = servis;

        expenseAnalyzer = new ExpenseAnalyzer(servis);
        analiz = new SavingsAnalyzer(expenseAnalyzer);

        odemeServisi = new PaymentService();
        abonelikDepolama = new AbonelikDepolama(servis);
        odemeDepolama = new OdemeDepolama(odemeServisi, servis);
        ayarDepolama = new AyarDepolama();
    }

    private GuvenliGirdiOkuyucu okuyucu = new GuvenliGirdiOkuyucu();


    private ExpenseAnalyzer expenseAnalyzer;
    private SavingsAnalyzer analiz;
    private PaymentService odemeServisi;
    private AbonelikDepolama abonelikDepolama;
    private OdemeDepolama odemeDepolama;
    private AyarDepolama ayarDepolama;


    public void showMenu() {

        verileriYukle();

        while (true) {

            System.out.println("\n===== ABONELİK YÖNETİM SİSTEMİ =====");
            System.out.println("1 - Abonelik Ekle");
            System.out.println("2 - Abonelik Sil");
            System.out.println("3 - Abonelikleri Listele");
            System.out.println("4 - Tasarrufları Değerlendir");
            System.out.println("5 - Rapor Hazırla");
            System.out.println("0 - Çıkış");

            System.out.print("Seçiminiz: ");
            int secim = okuyucu.secimOku("Seçiminiz: ", 0, 5);

            switch (secim) {

                case 0:
                    verileriKaydet();
                    System.out.println("Çıkış Yapılıyor...");
                    return;

                case 1:
                    abonelikEklemeEkrani();
                    break;

                case 2:
                    abonelikSilmeEkrani();
                    break;

                case 3:
                    servis.listSubscriptions();
                    break;

                case 4:
                    tasarrufAnalizEkrani();
                    break;

                case 5:
                    raporHazirla();
                    break;

                default:
                    System.out.println("Geçersiz seçim!");
                    break;
            }
        }
    }

    private void verileriYukle() {
        try {
            abonelikDepolama.yukle();
            odemeDepolama.yukle();
            ayarDepolama.yukle();

            System.out.println("Kayıtlı veriler yüklendi.");

        } catch (DepolamaHatasi e) {
            System.out.println("Veriler yüklenirken hata: " + e.getMessage());
        }
    }

    private void abonelikEklemeEkrani() {

        System.out.println("\n--- ABONELİK EKLE ---");

        System.out.println("1 - Dijital Abonelik (Netflix, Spotify)");
        System.out.println("2 - Spor Salonu Üyeliği");
        System.out.println("3 - İnternet Üyeliği");
        System.out.println("4 - Telefon Faturası");

        int tur = okuyucu.secimOku("Abonelik Türü: ", 1, 4);

        if (tur < 1 || tur > 4) {
            System.out.println("Geçersiz abonelik türü!");
            return;
        }

        String ad = okuyucu.isimOku("Abonelik Adı: ");

        double ucret = okuyucu.fiyatOku("Aylık Ücret (TL): ");

        String date = okuyucu.tarihOku("Abonelik Tarihi (gg.aa.yyyy): ");

        Subscription yeniAbonelik = null;

        switch (tur) {

            case 1:
                yeniAbonelik = new DigitalSubscription(ad, ucret, date);
                break;

            case 2:
                yeniAbonelik = new GymSubscription( ad, ucret, date);
                break;

            case 3:
                yeniAbonelik = new InternetSubscription( ad, ucret, date);
                break;

            case 4:
                yeniAbonelik = new PhoneSubscription( ad, ucret, date);
                break;

            default:
                return;
        }

        if (yeniAbonelik == null) {
            System.out.println("Abonelik oluşturulamadı.");
            return;
        }

        servis.addSubscription(yeniAbonelik);
        verileriKaydet();

        System.out.println("Başarılı: " + ad + " sisteme eklendi!");
        System.out.println("Abonelik ID: " + yeniAbonelik.getId());
    }

    private void abonelikSilmeEkrani() {

        System.out.println("\n--- ABONELİK SİL ---");

        servis.listSubscriptions();

        int id = okuyucu.secimOku("Silmek istediğiniz aboneliğin ID numarası: ", 1, Integer.MAX_VALUE);

        servis.removeSubscription(id);
        verileriKaydet();
    }

    private void tasarrufAnalizEkrani() {
        System.out.println("\n--- TASARRUF ANALİZİ ---");

        double butceTutari = okuyucu.fiyatOku("Aylık bütçenizi girin (TL): ");

        Budget butce = new Budget(butceTutari);

        ayarDepolama.setButce(butce);
        verileriKaydet();

        double gerekliTasarruf = analiz.calculateRequiredSavings(butce);

        System.out.printf("Gerekli tasarruf miktarı: %.2f TL%n", gerekliTasarruf);
    }

    private void verileriKaydet() {
        try {
            abonelikDepolama.kaydet();
            odemeDepolama.kaydet();
            ayarDepolama.kaydet();

            System.out.println("Veriler başarıyla kaydedildi.");

        } catch (DepolamaHatasi e) {
            System.out.println("Veriler kaydedilirken hata: " + e.getMessage());
        }
    }

    private void raporHazirla() {
        System.out.println("\n--- ABONELİK RAPORU ---");

        double aylikHarcama = expenseAnalyzer.calculateMonthlyExpense();
        double yillikHarcama = expenseAnalyzer.calculateYearlyExpense();

        System.out.printf("Toplam aylık harcama: %.2f TL%n", aylikHarcama);
        System.out.printf("Tahmini yıllık harcama: %.2f TL%n", yillikHarcama);

        Budget butce = ayarDepolama.getButce();

        if (butce != null) {
            System.out.printf("Aylık bütçe: %.2f TL%n", butce.getMonthlyLimit());

            double kalanButce = expenseAnalyzer.calculateRemainingBudget(butce);

            if (expenseAnalyzer.isOverBudget(butce)) {
                System.out.printf("Bütçe aşımı: %.2f TL%n", -kalanButce);
            } else {
                System.out.printf("Kalan bütçe: %.2f TL%n", kalanButce);
            }
        } else {
            System.out.println("Henüz aylık bütçe belirlenmemiş.");
        }
        servis.listSubscriptions();
    }

}
