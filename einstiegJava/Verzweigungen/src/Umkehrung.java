import java.io.IOException;

public class Umkehrung {
    public static void main(String[] args) throws IOException {

        System.out.print("Wie viele Buchstaben soll das Array enthalten?");
        int anzahl = IO.readInteger();

        String[] array = new String[anzahl];
        String[] umgedrehetsArray = new String[anzahl];


        for (int i = 0; i < array.length; i++) {
            System.out.print("Buchstabe" + "\t" + (i + 1) + "\t" + "eingeben:");
            array[i] = IO.readString();
        }

        int i = 0;
        System.out.println("Umgedrehtes Array:");
        umgedrehetsArray[i] = array[array.length -1];
        System.out.print(umgedrehetsArray[i]);


        }

    }



