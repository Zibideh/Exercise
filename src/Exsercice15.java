public class Exsercice15 {
    public class TrouverMinimum {

        // Méthode pour trouver le minimum et son index
        public static void afficherMinimum(int[] tableau) {
            int min = tableau[0];
            int indexMin = 0;

            for (int i = 1; i < tableau.length; i++) {
                if (tableau[i] < min) {
                    min = tableau[i];
                    indexMin = i;
                }
            }

            // Affichage du tableau
            System.out.print("Tableau : [");
            for (int i = 0; i < tableau.length; i++) {
                System.out.print(tableau[i]);
                if (i < tableau.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");

            // Affichage du minimum
            System.out.println("Le minimum est " + min + " à la position " + indexMin);
        }

        public static void main(String[] args) {
            int[] tableau = {5, -3, 8, 2, -7, 4, 0, -1}; // Exemple avec 8 valeurs
            afficherMinimum(tableau); // Appel de la méthode
        }
    }
}
