import java.io.IOException;

public class Tonsignal {
    public static void main(String[] args) throws IOException {

        System.out.println("Welches Tonsignal wollen Sie glätten? ");
        int zahlen = IO.readInteger();

        int[] signal = new int[zahlen];

        for (int i = 0; i <= signal.length; i++) {
            System.out.println("#");
            signal[i] = IO.readInteger();
        }

        System.out.println("Ursprungssignal: ");
        for (int i = 0; i <= signal.length; i++) {
            System.out.println(signal[i]);
        }

             System.out.println("Geglättetes Signal: ");
            int erstZahl = (signal[0] + signal[1] / 2);
            int letzteZahl = (signal[signal.length - 1] + signal[signal.length- 2] / 2);

            for (int i = 0; i <= signal.length; i++) {
                System.out.println(signal[i] + signal[i + 1] + signal[i + 2] / 3);
            }
            System.out.println(erstZahl);
            System.out.println(letzteZahl);

        }
    }
