package tn.tuniprob.gestionmagasin;

import java.util.Scanner;

public class test{
    public static void main(String[]args){

        //partie 1
        Scanner input = new Scanner(System.in);
        produit produit_vide = new produit();
        produit p1 = new produit(1021, "Lait", "Delice");
        p1.set_Date(1,2,2026);
        produit p2 = new produit(2510, "Yaourt", "Vitalait");
        p2.set_Date(10,12,2026);
        produit p3 = new produit(3250, "Tomate", "Sicam", 1.200);
        p3.set_Date(31,10,2025);
        p1.afficher();
        p2.afficher();
        p3.afficher();
        p1.set_prix(0.700);
        p2.set_prix(550);
        System.out.println(" ");
        p1.afficher();
        p2.afficher();
        System.out.println(" ");
        System.out.println(p1);
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println(" ");

        //Exercice 2
        System.out.println("Exercice 2");
        magasin m1 = new magasin(1, "@a");
        magasin m2 = new magasin(2, "@b");
        m1.remplir(2);
        m2.remplir(1);
        m1.afficher();
        System.out.println(" ");
        m2.afficher();
        System.out.println(" ");
        magasin.calculate_total();
        System.out.println("nombre totale des magasins est: "+magasin.set_total());

        //Exercice 3
        System.out.println(" ");
        System.out.println("Exercice 3");
        produit s=new produit(1,"az",250);
        produit x=new produit(1,"az",250);
        s.comparer(x);
        produit p=new produit(1,"a",10);
        produit n=new produit(1,"a",10);
        produit.comparer(p,n);
        produit e=new produit(1,"a",10);
        System.out.println("la place de ce produit est dans la case de tableau numéro: "+m1.chercher(p));
        m1.supprimer_Produit(e);
        m1.afficher();
        magasin.aff_magasin(m1,m2);
    }
}
