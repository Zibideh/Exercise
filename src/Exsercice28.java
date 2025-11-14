import java.util.ArrayList;
public class Exsercice28 {

    public static void main(String[] args) {
        int[] tableauOriginal = {12, 7, 9, 4, 18, 21, 33, 40, 5, 6, 8, 13};
        int[] tableauPairs = extrairePairs(tableauOriginal);

        System.out.println("Tableau original :");
        afficherTableau(tableauOriginal);

        System.out.println("Tableau pairs :");
        afficherTableau(tableauPairs);
    }

    public static int[] extrairePairs(int[] tableau) {
        ArrayList<Integer> listePairs = new ArrayList<>();

        for (int n : tableau) {
            if (n % 2 == 0) {
                listePairs.add(n);
            }
        }
        // Conversion ArrayList → tableau
        int[] resultat = new int[listePairs.size()];
        for (int i = 0; i < listePairs.size(); i++) {
            resultat[i] = listePairs.get(i);

        }
        return resultat;
    }
        public static void afficherTableau(int[] t) {
            for (int n : t) {
                System.out.print(n + " ");
            }
            System.out.println();
        }

    }