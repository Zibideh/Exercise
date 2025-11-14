public class Exsercice24 {

  public static void main(String[] args){
      int[] nombres = {12, 7, 9, 4, 18, 21, 33, 40, 5, 6, 8, 13, 17, 2, 10};
      compterPairsImpairs(nombres);
  }
     public static void compterPairsImpairs(int[] tableau){
      int pairs  = 0;
      int impairs =0;

      for(int n:tableau){
          if(n % 2 == 0) {
              pairs++;
          }else {
              impairs++;
          }
      }
         System.out.println("Nombre de nombres pairs :" + pairs);
         System.out.println("Nombre de nombres impairs :" + impairs);
     }
}



