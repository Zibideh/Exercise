public class Exsercice19 {
    public static void main(String[] args) {
        int[] original = {3, 7, 12, -5, 0, 8, 4};

        System.out.println("Tableau original :");
        afficherTableau(original);

        int[] inverse = inverserTableau(original);

        System.out.println("Tableau inversé :");
        afficherTableau(inverse);
    }

    // Méthode pour inverser un tableau
    public static int[] inverserTableau(int[] tableau) {
        int[] copie = new int[tableau.length];
        for (int i = 0; i <= tableau.length -1; i++) {
            copie[i] = tableau[tableau.length - 1 - i];
        }
        return copie;
    }

    //Methode pour afficher un tableau
    public static void afficherTableau(int[] tableau) {
        for (int i = 0; i < tableau.length; i++) {
            System.out.println("Position " + i + " : " + tableau[i]);
        }
    }
}





