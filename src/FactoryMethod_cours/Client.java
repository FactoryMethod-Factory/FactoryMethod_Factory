package FactoryMethod_cours;

public class Client {

    public static void main(String[] args) {

        FabriqueProduit fabriqueproduit = new FabriqueProduit();

        Produit produit;

        // Affiche un produit de type A
        produit = fabriqueproduit.createProduit(FabriqueProduit.typeA);
        produit.methodeproduit();

        // Affiche un produit de type B
        produit = fabriqueproduit.createProduit(FabriqueProduit.typeB);
        produit.methodeproduit();

        // Affiche un produit de type C
        produit = fabriqueproduit.createProduit(FabriqueProduit.typeC);
        produit.methodeproduit();
    }
}
