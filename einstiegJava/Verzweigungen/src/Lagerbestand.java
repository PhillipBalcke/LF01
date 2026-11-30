import java.io.IOException;

public class Lagerbestand {
    public static void main(String[] args) throws IOException {
        do {
            System.out.print("Wie viele unterschiedliche Artikel haben Sie im Lager? ");
            int artikel = IO.readInteger();
            String[] artikels = new String[artikel];
            double[] preis = new double[artikel];
            int[] einzel = new int[artikel];
            int menge = 0;
            double ergebenis = 0;

            System.out.println("Erfassen Sie die einzelen Artikelbezeichnungen:");
            for (int i = 0; i < artikels.length; i++) {
                System.out.print("Name des Artikels" + "\t" + (i + 1) + "\t" + "eingeben:");
                artikels[i] = IO.readString();
            }

            System.out.println("Erfassen Sie jetzt den Einzelpreis jedes Artikels");
            for (int i = 0; i < artikels.length; i++) {
                System.out.print("Preis des Artikels" + "\t" + artikels[i] + "\t" + "eingeben: ");
                preis[i] = IO.readDouble();
            }
            System.out.println("Erfassen Sie jetzt die Anzahl der einzelen Artikel");
            for (int i = 0; i < artikels.length; i++) {
                System.out.print("Menge des Artikels " + "\t" + artikels[i] + "\t" + "eingeben: ");
                einzel[i] = IO.readInteger();
                menge = menge + einzel[i];
            }

            for (int i = 0; i < einzel.length; i++) {
                ergebenis += einzel[i] * preis[i];

            }

            System.out.println("In Ihrem Lager befinden sich insgesamt " + menge + "Artikel im Wert von " + ergebenis + "€");


            System.out.println("Wollen Sie eine weiter Berechnung durchführen dann geben sie [j] ein");
        } while (IO.readBoolean());
    }
}
