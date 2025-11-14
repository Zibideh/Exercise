public class Exsercice14 {
    //Méthode pour calculer le produit des éléments dans un tableau
    public static int calculerProduit(int[] tableau) {
        int produit = 1;

        for (int valeur : tableau) {
            produit *= valeur;
        }

        //Affichages du tableau
        System.out.print("Tableau :[");
        for (int i = 0; i < tableau.length; i++) {
            System.out.print(tableau[i]);
            if (i < tableau.length - 1) {
                System.out.print(", ");



                System.out.println("]");
                System.out.println("Produit des éléments : " + produit);

            }
        }

        return produit;
    }


        public static void main (String[]args) {
        //Calcule et affichage du produit*
            int[] tableau = {3,4,6,2} ;
        int produit = calculerProduit(tableau);


    }
        }





