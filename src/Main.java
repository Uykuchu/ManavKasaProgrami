import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Kaç Meyve Alınacak: ");
        int meyveSayisi = input.nextInt();
        double toplamPara = 0.0;
        for (int i = 1; i <= meyveSayisi; i++) {
            System.out.println(i+". Meyveyi giriniz: ");
            String meyve = input.next();
            System.out.print("Kaç Kilogram Olduğunu Yazınız: ");
            int kg = input.nextInt();
            double fiyat = MeyveChecker.Check(meyve, input);
            toplamPara += (kg*fiyat) ;
        }
        System.out.print("Toplam fiyat: "+toplamPara);
    }
}