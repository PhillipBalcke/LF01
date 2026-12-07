import java.io.IOException;

public class GemeinsameElemente {
    public static void main(String[] args) throws IOException {

        System.out.println("Wie viele Elemente sollen die Arrays enthalten?");
        int anzahl = IO.readInteger();
        int[] wert = new int[anzahl];

        System.out.println("Eingabe des ersten Arrays:");
        for(int i = 0; i < wert.length; i++) {
            System.out.println("Wert"+"\t"+(i+1)+"\t"+"eingeben: ");
            wert[i] = IO.readInteger();
        }
        System.out.println("Eingabe des zweiten Arrays: ");
        for(int i = 0; i < wert.length; i++) {
            System.out.println("Wert"+"\t"+(i+1)+"\t"+"eingeben: ");
            wert[i] = IO.readInteger();
        }


        System.out.println("Alle gemeinsamen Werte");


    }
}
