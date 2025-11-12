import java.util.Scanner;

public class Exsercice12 {
    //Méthode pour verifier si le mot de passe est correct
    public static boolean verifierleMotDePasse() {
        String motDePasseCorrect = "Java123";
        Scanner scanner = new Scanner(System.in);
        String saisie;
        int essaisRestants = 3;
        boolean motDePasseValide = false;

        while (essaisRestants > 0 && !motDePasseValide) {

            System.out.print("Entrez le mot de passe :");
            saisie = scanner.nextLine();

            if (saisie.equals(motDePasseCorrect)) {
                motDePasseValide = true;
            } else {
                essaisRestants--;
                if (essaisRestants > 0) {
                    System.out.println("Mot de passe incorrect.Il vous reste" + essaisRestants + "essai(s).");
                } else {
                    System.out.println("Accès refusé. Trop de tentatives.");
                }
            } if (motDePasseValide) {
                System.out.println("Mot de passe accepté. Bienvenue !");
                scanner.close();

            }
        }
        return motDePasseValide;
    }

    public static void main(String[] args) {
        verifierleMotDePasse();
    }
}


