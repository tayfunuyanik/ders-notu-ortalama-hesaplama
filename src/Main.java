import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int matematik = 0;
        int fizik = 0;
        int turkce = 0;
        int kimya = 0;
        int muzik = 0;
        int gecerliNotSayisi = 0;
        int toplamNot = 0;
        double notOrtalamasi = 0;
        Scanner inp = new Scanner(System.in);

        System.out.print("ONEMLI NOT: 0 ve 100 arasinda olmayan notlar gecersiz sayilacaktir!");
        System.out.print("Matematik Notunuz:");
        matematik = inp.nextInt();

        System.out.print("Fizik Notunuz: ");
        fizik = inp.nextInt();

        System.out.print("Turkce Notunuz: ");
        turkce = inp.nextInt();

        System.out.print("Kimya Notunuz: ");
        kimya = inp.nextInt();

        System.out.print("Muzik Notunuz: ");
        muzik = inp.nextInt();

        //Matematik
        if (matematik >= 0 && matematik <= 100) {
            toplamNot = toplamNot + matematik;
            gecerliNotSayisi++;
        } else {
            System.out.print("Matematik notu gecersiz, ortalamaya eklenmedi.");
        }

        //Fizik
        if (fizik >= 0 && fizik <= 100) {
            toplamNot = toplamNot + fizik;
            gecerliNotSayisi++;
        } else {
            System.out.print("Fizik notu gecersiz, ortalamaya eklenmedi.");
        }

        //Turkce
        if (turkce >= 0 && turkce <= 100) {
            toplamNot = toplamNot + turkce;
            gecerliNotSayisi++;
        } else {
            System.out.print("Turkce notu gecersiz, ortalamaya eklenmedi.");
        }

        //Kimya
        if (kimya >= 0 && kimya <= 100) {
            toplamNot = toplamNot + kimya;
            gecerliNotSayisi++;
        } else {
            System.out.print("Kimya notu gecersiz, ortalamaya eklenmedi.");
        }

        //Muzik
        if (muzik >= 0 && muzik <= 100) {
            toplamNot = toplamNot + muzik;
            gecerliNotSayisi++;
        } else {
            System.out.print("Muzik notu gecersiz, ortalamaya eklenmedi.");
        }

        if (gecerliNotSayisi > 0) {
            notOrtalamasi = (double) toplamNot / gecerliNotSayisi;
            if (notOrtalamasi >= 55) {
                System.out.println("Not ortalamaniz: " + notOrtalamasi);
                System.out.print("Gectiniz.");
            } else {
                System.out.print("Not ortalamaniz: " + notOrtalamasi);
                System.out.print("Kaldiniz");
            }
        }  else {
            System.out.print("Gecerli not girilmedigi icin ortalama hesaplanamadi!");
        }
    }
}