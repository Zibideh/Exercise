public class Exsercice13 {

        // Méthode pour doubler les valeurs d'un tableau
        public static int[] doublerValeurs(int[] tableauOriginal) {
            int[] tableauDouble = new int[tableauOriginal.length];
            for (int i = 0; i < tableauOriginal.length; i++) {
                tableauDouble[i] = tableauOriginal[i] * 2;
            }

            return tableauDouble;
        }

        public static void main(String[] args) {
            int[] tableau1 = {2, 5, 3, 8, 1};
            int[] tableau2 = doublerValeurs(tableau1);
            for (int num : tableau1) {
                System.out.print(num + " ");
            }
            System.out.println();
            for (int num : tableau2) {
                System.out.print(num + " ");
            }
    }
    }
