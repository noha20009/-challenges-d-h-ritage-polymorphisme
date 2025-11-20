package ch4;

public class Compte {
    int numero;
    double solde;

    public Compte(int numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public void verser(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("entrer un montant superieur de zero");
        }
    }

    public void retirer(double montant) {
        System.out.println("les detailles dans sous class");
    }
}
