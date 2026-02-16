import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner unos = new Scanner(System.in);

        System.out.print("Unesite rečenicu: ");
        String tekst = unos.nextLine();

        String[] rijeci = tekst.split(" ");

        for (int i = rijeci.length - 1; i >= 0; i--) {
            System.out.print(rijeci[i] + " ");
        }

        unos.close();
    }
}
