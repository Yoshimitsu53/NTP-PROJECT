
package ConsoleMenu;

import java.util.Scanner;

import subscription.SubscriptionService;
import subscription.DigitalSubscription;
import subscription.GymSubscription;
import subscription.InternetSubscription;
import subscription.PhoneSubscription;
import subscription.Subscription;
import storage.GirdiDogrulayici;

import analysis.Budget;
import analysis.ExpenseAnalyzer;
import analysis.SavingsAnalyzer;

public class ConsoleMenu {

    private SubscriptionService servis = new SubscriptionService();
    private int nextId = 1;

    private Scanner input = new Scanner(System.in);

    private ExpenseAnalyzer expenseAnalyzer = new ExpenseAnalyzer(servis);
    private SavingsAnalyzer analiz = new SavingsAnalyzer(expenseAnalyzer);

    public void showMenu() {

        while (true) {

            System.out.println("\n===== ABONELİK YÖNETİM SİSTEMİ =====");
            System.out.println("1 - Abonelik Ekle");
            System.out.println("2 - Abonelik Sil");
            System.out.println("3 - Abonelikleri Listele");
            System.out.println("4 - Tasarrufları Değerlendir");
            System.out.println("5 - Rapor Hazırla");
            System.out.println("0 - Çıkış");

            System.out.print("Seçiminiz: ");
            int secim = input.nextInt();
            input.nextLine();

            switch (secim) {

                case 0:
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
                    System.out.println("Abonelik Raporu");
                    break;

                default:
                    System.out.println("Geçersiz seçim!");
                    break;
            }
        }
    }

    private void abonelikEklemeEkrani() {

        System.out.println("\n--- ABONELİK EKLE ---");

        System.out.println("1 - Dijital Abonelik (Netflix, Spotify)");
        System.out.println("2 - Spor Salonu Üyeliği");
        System.out.println("3 - İnternet Üyeliği");
        System.out.println("4 - Telefon Faturası");

        System.out.print("Abonelik Türü: ");
        int tur = input.nextInt();
        input.nextLine();

        if (tur < 1 || tur > 4) {
            System.out.println("Geçersiz abonelik türü!");
            return;
        }

        System.out.print("Abonelik Adı: ");
        String ad = input.nextLine();

        System.out.print("Aylık Ücret (TL): ");
        double ucret = input.nextDouble();
        input.nextLine();

        String date;
        while (true) {
            System.out.print("Abonelik Tarihi (gg.aa.yyyy): ");
            try {
                date = GirdiDogrulayici.tarihKontrol(input.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }

        int id = nextId++;

        Subscription yeniAbonelik;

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

        servis.addSubscription(yeniAbonelik);

        System.out.println("Başarılı: " + ad + " sisteme eklendi!");
        System.out.println("Abonelik ID: " + id);
    }

    private void abonelikSilmeEkrani() {

        System.out.println("\n--- ABONELİK SİL ---");

        servis.listSubscriptions();

        System.out.print("Silmek istediğiniz aboneliğin ID numarası: ");
        int id = input.nextInt();
        input.nextLine();

        servis.removeSubscription(id);
    }

    private void tasarrufAnalizEkrani() {

        System.out.println("\n--- TASARRUF ANALİZİ ---");

        System.out.print("Aylık bütçenizi girin (TL): ");
        double butceTutari = input.nextDouble();
        input.nextLine();

        Budget butce = new Budget(butceTutari);

        double gerekenTasarruf =
                analiz.calculateRequiredSavings(butce);

        System.out.println("\n--- ANALİZ SONUCU ---");

        if (gerekenTasarruf > 0) {
            System.out.println(
                    "Bütçenizi aşmamak için gereken tasarruf: "
                            + gerekenTasarruf + " TL"
            );
        } else {
            System.out.println("Mevcut abonelikleriniz bütçenizi aşmıyor.");
        }
    }
}
