import java.io.IOException;

public class Verschieben {
    public static void main(String[] args) throws IOException {

        System.out.println("Wie viele Elemente soll das Array enthalten?");
        int anzahl = IO.readInteger();

        double[] wert = new double[anzahl];

        for (int i = 0; i < wert.length; i++) {
            System.out.print("Wert" + "\t" + (i + 1) + "\t" + "eingeben: ");
            wert[i] = IO.readDouble();
        }
        System.out.print("Um wie viele Stellen sollen die Werte verschoben werden?");
        int stellen = IO.readInteger();
        System.out.print("Soll nach rechts[r] oder nach links [l] verschoben werden?");
        String richtung = IO.readString();

        System.out.println("Array mit den verschobenen Werten:");

        switch (richtung.toLowerCase()) {

            case "r":
                for (int i = 0; i < wert.length; i++) {
                    System.out.println(wert[i]);
                }
            case "l":
                for (int i = 0; i < wert.length; i++) {
                    System.out.println(wert[i]);
                }


        }

    }
}
