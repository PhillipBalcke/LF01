import java.util.Random;

public class Lotto6Aus49 {
    public static void main(String[] args) {

        Random random = new Random();
        int wuerfel;
        int n = 6;
        int superzahl;

        System.out.println("Lottozahlen + Superzahl");
        for (int i = 1; i <= n; i++) {
            wuerfel = random.nextInt(49) + 1;

            System.out.print(wuerfel + "\t" + "|");
        }
        int i = 1;
        for (int j = 1; j <= i; j++) {
            superzahl = random.nextInt(9) + 1;
            System.out.println("Superzahl =" + superzahl);
        }

    }
}
