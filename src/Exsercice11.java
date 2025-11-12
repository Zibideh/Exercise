import java.util.Scanner;

public class Exsercice11 {
    public static void menu() {
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            System.out.println("/n--- Menu Convertissieur ---");
            System.out.println("1. Celsius vers Fahrenheit");
            System.out.println("2.  Fahrenheit vers Celsius");
            System.out.println("3. Quitter");
            System.out.print("Votre choix :");
            choix = scanner.nextInt();
        }
            while (choix != 3) ;

            switch (choix) {

                case 1:
                    System.out.print("Entrez la température en °C : ");
                    double celsius = scanner.nextDouble();
                    double fahrenheit = celsiusVersFahrenheit(celsius);
                    System.out.println(celsius + "°C = " + fahrenheit + "°F");
                    break;

                case 2:
                    System.out.print("Entrez la température en °F : ");
                    fahrenheit = scanner.nextDouble();
                    celsius = fahrenheitVersCelsius(fahrenheit);
                    System.out.println(fahrenheit + "°F = " + celsius + "°F");
                    break;

                case 3:
                    System.out.println("Fin du convertisseur.");
                    break;
                default:
            }       System.out.println("Choix invalide veuillez 1,2 ou 3.");
        }
    }
      //Méthode pour convertir Celsius vers Fahrenheit
    public static double celsiusVersFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;

    }


    //Méthode pour convertir  Fahrenheit vers Celsius
    public static double fahrenheitVersCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {


    }





