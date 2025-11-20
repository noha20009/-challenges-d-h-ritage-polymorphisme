package ch1;


    class Cercle extends Forme {
        double rayon;
        public Cercle(double rayon) {
            super(rayon*rayon*Math.PI);
            this.rayon = rayon;
        }

    }

