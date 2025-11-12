public class Exsercice17 {

    public static void main(String[] args){
        int[] nombre = {5,-3,0,12,-7, 0, 8,-1,0,4};

        compterCategories(nombre);
    }
      //Methode pour compter et afficher las categories
       public static void compterCategories(int[]tableau){
        int negatifs = 0;
        int nuls = 0;
        int positifs = 0;

        for(int nombre: tableau){
            if (nombre < 0) {
                negatifs++;
            } else if (nombre == 0) {
                nuls++;
            } else {
                positifs++;

            }
        }
           System.out.println("Nombre négatifs :"+ negatifs);
           System.out.println("Nombre nuls :"+ nuls);
           System.out.println("Nombre positifs :"+ positifs);
        }
       }

