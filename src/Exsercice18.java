import java.util.Scanner;

public class Exsercice18 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int taille;

        //Demande de la taille de tableau
      do {
          System.out.println("Combien de nomber voulez vous entrer (maximum 10) ?");
          taille = scanner.nextInt();
      } while (taille < 1 || taille > 10);

      int[] tableau = new int[taille];

      //Saisie des nombres
        for(int i = 0; i < taille;i++){
            System.out.print("Entrez le nombre " + (i + 1) + " : ");
            tableau[i] = scanner.nextInt();
        }
        //Affichage du tableau
        System.out.println("Voici les nombres que vous avez entrés :");
        for (int i = 0; i < taille; i++) {
            System.out.println("Position " + i + " : " + tableau[i]);
        }

        scanner.close();



    }
}
