package ch1;


    class Rectangle extends Forme {
        double largeur;
        double hauteur;
        public Rectangle( double largeur,double hauteur){
            super( largeur * hauteur);
            this.largeur=largeur;
            this.hauteur=hauteur;
        }
}
