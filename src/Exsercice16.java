public class Exsercice16 {

    public static void afficherEcartsNote() {
        // Tableau de 5 notes
        int[] notes = {12, 15, 10, 18, 15};
        int somme = 0;
        //Calcule de la somme
        for (int i = 0; i < notes.length; i++) {
            somme += notes[i];
        }
        //Calcule  de la moyenne

        double moyenne = (double) somme / notes.length;
        System.out.println("Moyenne:" + moyenne);

        //Afichage des écarts pour chaque notes
        for (int i = 0; i < notes.length; i++) {
            double ecarts = notes[i] - moyenne;

            //Ajouter + devant les valeurs positives

            String signe = (ecarts > 0) ? "+" : "";

            System.out.println("Note " + (i + 1) + " : " + notes[i] + ", écart : " + signe + ecarts);
        }
    }

    public static void main(String[] args) {
        afficherEcartsNote(); // Appel de la méthode
    }
}



