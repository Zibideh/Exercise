import java.util.Arrays;
public class Exsercice22 {
    public static void main(String[] args) {

        //Création du  premier tableau
        int[] tableauOriginal = {10, 20, 30, 40, 50};

        //Copie du tableau via une méthode
        int[] tableauCopie = copierTableau(tableauOriginal);

        //Affichage des deux tableau
        System.out.println("Tableau original : " + Arrays.toString(tableauOriginal));
        System.out.println("Tableau copié    : " + Arrays.toString(tableauCopie));

    }

    //Méthode pour copier un tableau
    public static int[] copierTableau(int[] source) {
        int[] copie = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            copie[i] = source[i];
        }
        return copie;
    }
}
