import java.util.Scanner;

public class Exsercice20 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] tableau = {12, 45, 78, 23, 56, 89, 34};
        System.out.println("Tableau :");
        for (int num :tableau) {
            System.out.println(num + "");
        }
        System.out.println();

        System.out.print("Quel nombre  voulez - vuos rechercher ?");
        int nombreRecherche = scanner.nextInt();

        int position = rechercheNobre(tableau, nombreRecherche);
        if (position != -1) {
            System.out.println("Le nombre " + nombreRecherche + " se trouve à la position " + position + " (index).");
        } else{
            System.out.println("Le nombre " + nombreRecherche + " n'existe pas dans le tableau.");
        }
        scanner.close();

    }

    //Methode pour rechercher un nombre dans un tableau
    public static int rechercheNobre(int[] tableau, int valeur) {

        for(int i = 0; i < tableau.length; i++){
            if(tableau[i] == valeur){
                return i; // Retourne l'index dès qu'on trouve la valeur

            }
        }
        return -1; // Retourne -1 si la valeur n'est pas trouvée

    }

}
