import java.util.Scanner;

public class Exsercice21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Création du tableau avec des doublons
        int[] tableau = {12, 45, 78, 12, 23, 45, 12, 89, 45};

        //Affichage du tableau
        System.out.println("Tableau :");
        for (int num : tableau) {
            System.out.println(num + "");
        }
        System.out.println();

        //Demande un nombre à rechercher
        System.out.println("Quel nombre voulez - vous rechercher ?");
        int nombreRecher = scanner.nextInt();

        // Appel de la méthode pour compter les occurrences
        int occurrences = compterOccurrences(tableau,nombreRecher );

        // Affichage du résultat
        if (occurrences > 0) {
            System.out.println("Le nombre" + nombreRecher + "apparaît" + occurrences + "Fois dans le tableau.");
        } else {
            System.out.println("Le nombre" + nombreRecher + "n'apparaît pas dans la tableau.");
        }
        scanner.close();
    }

    //Méthode pour compter les occurrence d'un nombre
    public static int compterOccurrences(int[] tableau, int valeur) {
        int compteur = 0;
        for (int num : tableau) {
            if (num == valeur) {
                compteur++;
            }

        }
        return compteur;
    }
}