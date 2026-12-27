import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pin = 1234;
        double bilanci = 1000;
        int zgjedhja = 0;

        System.out.println("=== MIRE SE VINI NE ATM ===");

        System.out.print("Shkruani PIN-in: ");
        int pinPerdoruesit = input.nextInt();

        if (pinPerdoruesit != pin) {
            System.out.println("PIN-i eshte gabim!");
            input.close();
            return;
        }

        System.out.println("Hyrja u realizua me sukses!");

        while (zgjedhja != 4) {

            System.out.println("\n===== MENUJA ATM =====");
            System.out.println("1. Kontrollo bilancin");
            System.out.println("2. Terhiq para");
            System.out.println("3. Depozito para");
            System.out.println("4. Dil");

            System.out.print("Zgjedh opsionin: ");
            zgjedhja = input.nextInt();

            switch (zgjedhja) {

                case 1:
                    System.out.println("Bilanci juaj: " + bilanci + " EUR");
                    break;

                case 2:
                    System.out.print("Shuma per terheqje: ");
                    double terheqja = input.nextDouble();

                    if (terheqja > 0 && terheqja <= bilanci) {
                        bilanci = bilanci - terheqja;
                        System.out.println("Terheqja u realizua!");
                        System.out.println("Bilanci i ri: " + bilanci + " EUR");
                    } else {
                        System.out.println("Shume e pavlefshme ose bilanc i pamjaftueshem!");
                    }
                    break;

                case 3:
                    System.out.print("Shuma per depozitim: ");
                    double depozita = input.nextDouble();

                    if (depozita > 0) {
                        bilanci = bilanci + depozita;
                        System.out.println("Depozitimi u realizua!");
                        System.out.println("Bilanci i ri: " + bilanci + " EUR");
                    } else {
                        System.out.println("Shume e pavlefshme!");
                    }
                    break;

                case 4:
                    System.out.println("Faleminderit qe perdoret ATM!");
                    break;

                default:
                    System.out.println("Opsion i pavlefshem!");
            }
        }

        input.close();
    }
}