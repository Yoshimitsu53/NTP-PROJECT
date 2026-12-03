package storage;

import java.util.Scanner;

// Kullanıcıdan klavyeyle bilgi alan sınıf.
// Yanlış giriş yapılırsa program çökmez, doğru girilene kadar tekrar sorar.

public class GuvenliGirdiOkuyucu {

    private Scanner tarayici; // klavyeden okuma yapan nesne

    public GuvenliGirdiOkuyucu() {
        tarayici = new Scanner(System.in);
    }


    public String isimOku(String soru) {
        while (true) {
            System.out.print(soru);
            String girilen = tarayici.nextLine();
            try {
                return GirdiDogrulayici.isimKontrol(girilen);
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }


    public double fiyatOku(String soru) {
        while (true) {
            System.out.print(soru);
            String girilen = tarayici.nextLine();
            try {
                return GirdiDogrulayici.fiyatKontrol(girilen);
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }


    public String tarihOku(String soru) {
        while (true) {
            System.out.print(soru);
            String girilen = tarayici.nextLine();
            try {
                return GirdiDogrulayici.tarihKontrol(girilen);
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }


    public int secimOku(String soru, int enKucuk, int enBuyuk) {
        while (true) {
            System.out.print(soru);
            String girilen = tarayici.nextLine();
            try {
                return GirdiDogrulayici.secimKontrol(girilen, enKucuk, enBuyuk);
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }
}