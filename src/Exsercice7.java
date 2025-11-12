import java.util.Scanner;

public class Exsercice7 {
    //  Méthode pour calculer la somme jusqu'a ce que l'utilisateur entre 0

  public static void calculerSomme(){
      Scanner scanner = new Scanner(System.in);
      int somme = 0;
      int nombre;

      System.out.println("Entrea des nombre à additionner (0 pour arrêter) :");

      do {
          System.out.println("Nombre :");
          nombre = scanner.nextInt();
          somme += nombre;
      } while (nombre  != 0);
      System.out.println("Somme total :" + somme);
      }
      public static void main(String[] args) {
      calculerSomme(); //Appel de la méthode

  }

}
