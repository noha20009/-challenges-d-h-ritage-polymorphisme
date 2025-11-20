package ch2;


    class EmployeHoraire extends Employe {
        double heuresTravaillees;
        double tauxHoraire;

        public EmployeHoraire(String nom,double heuresTravaillees,double tauxHoraire){
            super(nom,heuresTravaillees*tauxHoraire);
            this.heuresTravaillees=heuresTravaillees;
            this.tauxHoraire=tauxHoraire;
        }
    }

