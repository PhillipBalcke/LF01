import java.io.IOException;
import java.text.DecimalFormat;

public class Bevoelkerung {
    public static void main(String[] args) throws IOException {
        do {
            DecimalFormat df = new DecimalFormat("#,##0.00");

            System.out.print("Bitte die aktuelle Populationsgröße in Milliarden eingeben: ");
            double groeße = IO.readDouble();
            System.out.print("Bitte den Jährlichen Zuwachs in Prozent eingeben: ");
            double jeahrlichenZuwach = IO.readDouble();
            System.out.print("Bitte die Laufzeit der Prognose in Jahren eingeben: ");
            int jahrelaufzeit = IO.readInteger();

            double newgroeße = groeße;

            double[] population = new double[jahrelaufzeit];
            double ergbeniss = 0;

            System.out.println("Jahr" + "\t\t\t" + "Population");

            for (int i = 0; i <= population.length; i++) {

                if ((newgroeße - groeße) > (groeße / 10)) ;
                {
                    String stern = "*";

                    System.out.println(i + "\t\t\t\t" + df.format(newgroeße) + stern);
                    double populationsgroeße = newgroeße / 100 * jeahrlichenZuwach;
                    newgroeße += populationsgroeße;
                    population[i] = newgroeße;
                }
            }

            System.out.println("Wollen Sie eine weiter Berechnung durchführen dann geben sie [j] ein");
        } while (IO.readBoolean());


    }
}
