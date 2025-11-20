package ch1;

    class Triangle extends Forme {
        double base;
        double hauteur;
        public Triangle(double base,double hauteur){
            super( (base * hauteur)/2);
            this.base=base;
            this.hauteur=hauteur;
        }
}
