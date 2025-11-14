import java.util.Arrays;

public class Exsercice23 {
    public static void main(String[] args) {

        //Création du tableau
        int[] carres = {10};

        //Remplissage du tableau avec des carrés
        remplirCarres(carres);

        //Affichage du tableau
        System.out.println("Tableau des carrés de 1 à 10 :");
        System.out.println(Arrays.toString(carres) );
    }
    //Méthode pour remplire le tableau avec les carrés
    public static void remplirCarres(int[]tableau){
        for(int i = 0; i < tableau.length;i++){
            tableau[i] = (i + 1) * (i + 1); // carré de (i+1)
        }
    }
 }
