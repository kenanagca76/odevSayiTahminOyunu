package org.example;


import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int rastgeleSayi = random.nextInt(101); // 0-100 arası
        int tahmin;
        int denemeSayisi = 0;

        System.out.println("0 ile 100 arasında bir sayı tuttum. Tahmin et!");

        do {
            System.out.print("Tahmininiz: ");
            tahmin = scanner.nextInt();
            denemeSayisi++;

            if (tahmin < rastgeleSayi) {
                System.out.println("Daha büyük bir sayı girin.");
            } else if (tahmin > rastgeleSayi) {
                System.out.println("Daha küçük bir sayı girin.");
            } else {
                System.out.println("Tebrikler! Doğru tahmin 🎉");
                System.out.println("Toplam deneme sayısı: " + denemeSayisi);
            }

        } while (tahmin != rastgeleSayi);

        scanner.close();
    }
}


