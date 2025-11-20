package ch4;

    class CompteEpargne extends Compte {
        double tauxInteret;

        public CompteEpargne(int numero, double soldeInitial, double tauxInteret) {
            super(numero, soldeInitial);
            this.tauxInteret = tauxInteret;
        }
        @Override
        public void retirer(double montant){
            if(solde-montant>=0){
                solde-=montant;
                System.out.println("votre nouveau solde est " +solde);
            }else{
                System.out.println("votre solde insuffisant");
            }
        }
        public void appliquerInteret(){
            double interets = solde * tauxInteret / 100;
            solde += interets;
            System.out.println("Intérêts appliqués : " + interets + "  Nouveau solde : " + solde);
        }
    }

