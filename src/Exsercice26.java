public class Exsercice26 {
    public static void main(String[] args) {
        double[] notes = {17.5, 14.0, 9.5, 12.3, 16.8, 10.0, 8.7, 13.5, 11.0, 18.2};
        analyserMentions(notes);
    }
    public static void analyserMentions(double[] notes){
        int tresBien = 0;
        int bien = 0;
        int passible = 0;
        int echec = 0;

        for(double note : notes){
            if (note >= 16){
                tresBien++;
            } else if (note >= 12) {
                bien++;
            } else if (note >= 10) {
                passible++;
            } else {
                echec++;
            }
        }
        System.out.println("Mention TresBien ( >= 16)" +  tresBien);
        System.out.println("Mention Bien (>= 12)" + bien);
        System.out.println("Passible (>= 10)" + passible);
        System.out.println("Échec (>= 10)" + echec);
    }
}