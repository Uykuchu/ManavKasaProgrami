import java.util.Scanner;

public class MeyveChecker {
    public static double Check(String meyve, Scanner input) {
        double fiyat;
        meyve = meyve.toLowerCase();
        switch (meyve) {
            case "armut":
                fiyat = 2.14;
                break;
            case "elma":
                fiyat = 3.67;
                break;
            case "domates":
                fiyat = 1.11;
                break;
            case "muz":
                fiyat = 0.95;
                break;
            case "patlican":
                fiyat = 5.00;
                break;
            default:
                System.out.print("Fiyatı Bilinmeyen Bir Meyve Girdiniz Fiyat Giriniz: ");
                fiyat = input.nextDouble();
                break;
        }
        return fiyat;
    }
}
