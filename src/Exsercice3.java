import java.util.Scanner;


    //Methode pour affichertable de multiplicaton
    public static void affichertable(int nombre) {
        System.out.println("Table de multiplication de " + nombre + " :");
        for (int i = 1; i <= 10; i++) {
            System.out.println(nombre + " x " + i + " = " + (nombre * i));
        }
    }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrez un nombre : ");
            int n = scanner.nextInt();

            affichertable(n); // Appel de la méthode


        }



