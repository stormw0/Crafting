import java.util.Scanner;

public class SecretCarGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Araba oyununa hoş geldiniz!");
        System.out.println("Başlamak için bir tuşa basın...");
        scanner.nextLine();

        int speed = 0;
        String choice;

        do {
            System.out.println("Mevcut hız: " + speed + " km/h");
            System.out.println("Hız arttırmak için 'a', hız azaltmak için 'd', durmak için 'q' tuşlayın.");
            choice = scanner.nextLine();

            if (choice.equals("a")) {
                speed += 10;
                System.out.println("Hızınız arttı!");
            } else if (choice.equals("d")) {
                speed -= 10;
                if (speed < 0) speed = 0;
                System.out.println("Hızınız azaldı!");
            }
        } while (!choice.equals("q"));

        System.out.println("Oyun bitti. Hızınız: " + speed + " km/h");
        scanner.close();
    }
}