import java.util.Scanner;

public class Arvauspeli {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String oikeaNimi = "Matti";
        String arvaus = "";

        while (!arvaus.equals(oikeaNimi)) {
            System.out.println("Arvaa nimi:");
            arvaus = scanner.nextLine();

            if (arvaus.equals(oikeaNimi)) {
                System.out.println("Onneksi olkoon!");
            } else {
                System.out.println("Väärin! Yritä uudelleen.");
            }
        }

        scanner.close();
    }
}