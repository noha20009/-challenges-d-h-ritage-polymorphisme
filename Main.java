//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//package ch1;
//public class Main {
//    public static void main(String[] args) {
//        Forme c = new Cercle(4);
//        Forme r = new Rectangle(5, 2);
//        Forme t = new Triangle(6, 8);
//        System.out.println("aire de rectangle est: " + c.calculerAire());
//        System.out.println("aire de cercle est: " + r.calculerAire());
//        System.out.println("aire de triangle est: " + t.calculerAire());
//
//    }
//}
//package ch2;
//
//public class Main{
//    public static void main(String[] args) {
//        Employe e = new EmployeHoraire("nouha",12, 43);
//        Employe e1 =new EmployeCommission("nouhayla",400,45);
//        System.out.println("le salair de " +e.nom+" est: " +e.calculerSalaire());
//        System.out.println("le salaire de " +e1.nom+ " est: " +e1.calculerSalaire());
//
//    }
//}
//package ch3;
//
//public class Main{
//    public static void main(String[] args) {
//        Chien c = new Chien();
//        c.faireSon();
//        chat c1 = new chat();
//        c1.faireSon();
//        Vache v = new Vache();
//        v.faireSon();
//    }
//}
//package ch4;
//
//public class Main{
//    public static void main(String[] args) {
//
//
//                CompteCourant cc = new CompteCourant(1, 500, 200);
//                CompteEpargne ce = new CompteEpargne(2, 1000, 5);
//
//                cc.retirer(600);
//                cc.retirer(200);
//
//                ce.retirer(200);
//                ce.retirer(2000);
//                ce.appliquerInteret();
//            }
//        }
package ch5;

public class Main{
    public static void main(String[] args) {

        Paiement p1 = new PaiementCarte("1234-5678-9999-0000");
        Paiement p2 = new PaiementCash();
        Paiement p3 = new PaiementVirement("FR76 1234 5678 9012 3456");

        p1.effectuerPaiement(200);
        p2.effectuerPaiement(50);
        p3.effectuerPaiement(1000);
    }
}



