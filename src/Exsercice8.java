import java.util.Scanner;

public class Exsercice8 {
    // Méthode pour compter les nombres de chiffres
    public static int compterChiffre(int nombre){
        if(nombre == 0) return 1;

        int compteur =0;
        int valeurAbsolue = Math.abs(nombre); //Pour gérer les nombres négatifs

        while (valeurAbsolue > 0){
            valeurAbsolue /= 10;
            compteur++;
        }
        return compteur;
    }
      public static void main(String[] args){
          Scanner scanner = new Scanner(System.in);
          System.out.println("Entrez un nombre entier :");
           int n= scanner.nextInt();
           int nbChiffres = compterChiffre(n);
          System.out.println(n + " contient " + nbChiffres + " chiffre(s).");
      }
}




