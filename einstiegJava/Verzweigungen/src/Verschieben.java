import java.io.IOException;

public class Verschieben {
    public static void main(String[] args) throws IOException {

        System.out.print("Wie viele Elemente soll das Array enthalten?");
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


        double[] verschoben = new double[anzahl];

        if (anzahl > 0) {
            int schritte = stellen % anzahl;

            for (int i = 0; i < anzahl; i++) {
                int zielPlatz;
                if (richtung == "r" || richtung == "R") {
                    zielPlatz = (i + schritte) % anzahl;
                } else {
                    zielPlatz = (i - schritte + anzahl) % anzahl;
                }
                verschoben[zielPlatz] = wert[i];
            }
        }

        System.out.println("Array mit den verschobenen Werten:");
        for (int i = 0; i < verschoben.length; i++) {
            System.out.println(verschoben[i]);
        }

    }

}

