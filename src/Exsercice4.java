
public class Exsercice4 {
    public static int factorielle(int n) {
        if (n == 0) {
            return 1;
        }
        int result = 1;
        for (int i = n; i >= 0; i--) {
            result = result * i;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(factorielle(5));


    }
}