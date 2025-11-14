public class Exsercice25 {
        public static void main(String[] args) {
            double[] temperatures = {14.5, 17.2, 13.8, 19.0, 16.4, 15.1, 18.3};

            double moyenne = calculerMoyenne(temperatures);
            double max = trouverMax(temperatures);
            double min = trouverMin(temperatures);

            System.out.printf(" Température moyenne : %.2f°C%n", moyenne);
            System.out.println(" Température la plus chaude : " + max + "°C");
            System.out.println(" Température la plus froide : " + min + "°C");
        }

        public static double calculerMoyenne(double[] t) {
            double somme = 0;
            for (double temp : t) {
                somme += temp;
            }
            return somme / t.length;
        }

        public static double trouverMax(double[] t) {
            double max = t[0];
            for (double temp : t) {
                if (temp > max) {
                    max = temp;
                }
            }
            return max;
        }

        public static double trouverMin(double[] t) {
            double min = t[0];
            for (double temp : t) {
                if (temp < min) {
                    min = temp;
                }
            }
            return min;
        }
    }
