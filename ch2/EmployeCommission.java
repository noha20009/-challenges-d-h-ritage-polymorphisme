package ch2;


    class EmployeCommission extends Employe {
        double ventes;
        double commission;
        public EmployeCommission( String nom,double ventes,double commission){
            super(nom,ventes *commission);
            this.ventes=ventes;
            this.commission=commission;
        }
    }
