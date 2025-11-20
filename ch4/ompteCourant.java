package ch4;

public class ompteCourant {
    class CompteCourant extends Compte {
        double decouvertMax;

        public CompteCourant(int numero, double soldinial, double decouvertMax) {
            super(numero, soldinial);
            this.decouvertMax = decouvertMax;
        }

        @Override
        public void retirer(double montant) {
            if (solde - montant >= -decouvertMax) {
                solde -= montant;
                System.out.println("l'operation est passe avec succue");
            } else {
                System.out.println(" vous avez depassez limite maximal");
            }
        }
    }
}


