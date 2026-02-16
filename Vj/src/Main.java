import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unesite niz znakova:");
        String unos = scanner.nextLine();

        int brojSlova = 0;
        int brojBrojeva = 0;
        int brojOstalih = 0;

        for (char c : unos.toCharArray()) {
            if (Character.isLetter(c)) {
                brojSlova++;
            } else if (Character.isDigit(c)) {
                brojBrojeva++;
            } else {
                brojOstalih++;
            }
        }

        System.out.println("Slova: " + brojSlova);
        System.out.println("Brojevi: " + brojBrojeva);
        System.out.println("Ostali znakovi: " + brojOstalih);

        scanner.close();
    }
}