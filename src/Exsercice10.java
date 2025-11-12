import java.util.Scanner;

public class Exsercice10 {
    // Méthode pour afficher "Bonjour"
    public static void menu(){
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Afficher \"Bonjour\"");
            System.out.println("2. Afficher \"Au revoir\"");
            System.out.println("3. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    direBonjour();
                    break;
                case 2:
                    direAurevoir();
                    break;
                case 3:
                    System.out.println("Fin de programme.");
                    break;
                default:
                    System.out.println("Choix invalide. veuillez entrer 1,2 ou 3.");

            }
        } while (choix != 3);
    }
    }
    public static void direBonjour() {
        System.out.println("Bonjour !");
    }

    // Méthode pour afficher "Aurevoir"
    public static void direAurevoir() {
        System.out.println("Au revoir !");
    }

    public static void main(String[] args) {

    }
