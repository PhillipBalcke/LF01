import java.io.IOException;
import java.util.Arrays;





public class Duplikate {
    public static void main(String[] args) throws IOException {
        System.out.println("Wie viele Elemente soll das Array enthalten?");
        int anzahl = IO.readInteger();

        int[] wert = new int[anzahl];

        for (int i = 0; i < wert.length; i++) {
            System.out.println("Wert" + "\t" + (i + 1) + "\t" + "eingeben");
            wert[i] = IO.readInteger();
        }

        int[] ohneDuplikate = new int[]{0}; //Arrays.stream(wert);
                                   // .distinct()
                                    //.toArray();


        System.out.println("Alle Werte ohne Duplikate:");
        for (int i = 0; i < ohneDuplikate.length; i++) {
            System.out.println("ohneDuplikate[i]");
            if (i < ohneDuplikate.length - 1) {
                System.out.println("\t");
            }
        }


    }



}

/*

import java.io.IOException;
import java.util.Arrays;


public class Duplikate {
    public static void main(String[] args) throws IOException {
        System.out.print("Wie viele Elemente soll das Array enthalten?");
        int anzahl = IO.readInteger();

        int[] wert = new int[anzahl];

        for (int i = 0; i < wert.length; i++) {
            System.out.print("Wert" + "\t" + (i + 1) + "\t" + "eingeben:");
            wert[i] = IO.readInteger();
        }

        int[] ohneDuplikate = new int[anzahl];

        System.out.println("Alle Werte ohne Duplikate:");
        for (int i = 0; i < ohneDuplikate.length; i++) {
            System.out.print(ohneDuplikate[i]);
            if (i < ohneDuplikate.length - 1) {
                System.out.println("\t");
            }
        }
*/