public class Exsercice27 {
    public static void main(String[] args) {
        int[] tableau1 = {1, 2, 3, 4, 5, 6};
        int[] tableau2 = {1, 2, 3, 4, 5, 6};

        if(sontIdentiques(tableau1,tableau2)) {
            System.out.println("Les tableaux sont identiques.");
        }else {
            System.out.println("Les tableaux sont diférentes.");

        }
    }
    public static boolean sontIdentiques(int[] t1, int[] t2){
        if (t1.length != t2.length) return false;

        for(int i = 0; i < t1.length;i++ ){
            if(t1[i] != t2[i]){
                return false;
            }
        }
        return true;
    }
}

