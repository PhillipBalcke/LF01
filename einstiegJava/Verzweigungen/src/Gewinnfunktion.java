import java.io.IOException;
import java.text.DecimalFormat;

public class Gewinnfunktion {
    public static void main(String[] args) throws IOException {
       do {
           DecimalFormat df = new DecimalFormat("#,##0.00");

           System.out.print("1. Koeffizient: ");
           double k1 = IO.readDouble();
           System.out.print("2. Koeffizient: ");
           double k2 = IO.readDouble();
           System.out.print("3. Koeffizient: ");
           double k3 = IO.readDouble();

           System.out.print("Minimale Produktionsmenge: ");
           int min = IO.readInteger();
           int[] minimal = new int[min];

           System.out.print("Maximale Produktionsmenge: ");
           int max = IO.readInteger();
           int[] maximal = new int[max];

           double[] gewinn = new double[]{Math.pow(-k1, 2 + k2 - k3)};

           for(int i = 0; i < maximal.length; i++) {
               System.out.println(df.format(gewinn[i]));


           }





           System.out.println("Wollen Sie eine weitere Berechnung durchführen dann geben sie [j] ein");
       } while (IO.readBoolean());
    }
}
