import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock();
        Client client = new Client("Amal", 20, "50111222");

        Administrateur admin = new Administrateur ("Ali", 35, "20111222", stock);

        int choix = -1;

        while (choix != 2) {
            System.out.println("0 : Gerant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            if (choix == 0) {
                int cGerant = -1;
                while (cGerant != 0) {
                    System.out.println("1 : Afficher le stock");
                    System.out.println("2 : Modifier un article");
                    System.out.println("3 : Supprimer un article");
                    System.out.println("0 : Quitter");
                    System.out.print("Choix : ");
                    cGerant = sc.nextInt();
                    sc.nextLine();

                    if (cGerant == 1) {
                        admin.afficherStock();
                    } else if (cGerant == 2) {
                        System.out.print("Reference : ");
                        String ref = sc.nextLine();
                        System.out.print("Nom : ");
                        String nom = sc.nextLine();
                        System.out.print("Prix : ");
                        double prix = sc.nextDouble();
                        System.out.print("Quantite : ");
                        long qte = sc.nextLong();
                        sc.nextLine();
                        admin.modifierArticle(ref, nom, prix, qte);
                    } else if (cGerant == 3) {
                        System.out.print("Reference : ");
                        String ref = sc.nextLine();
                        admin.supprimerArticle(ref);
                    }
                }
            } else if (choix == 1) {
                int cClient = -1;

                while (cClient != 7) {
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre a jour la quantite d'un article dans le panier");
                    System.out.println("4 : Supprimer un article du panier");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");
                    System.out.print("Choix : ");
                    cClient = sc.nextInt();
                    sc.nextLine();

                    if (cClient == 0) {
                        System.out.print("Reference : ");
                        String ref = sc.nextLine();
                        System.out.print("Quantite : ");
                        long qte = sc.nextLong();
                        sc.nextLine();
                        client.ajouterAuPanier(stock, ref, qte);
                    } else if (cClient == 1) {
                        client.afficherMonPanier();
                    } else if (cClient == 2) {
                        System.out.println("1 : Croissant | 2 : Decroissant");
                        int ordre = sc.nextInt();
                        sc.nextLine();
                        if (ordre == 1) {
                            client.afficherStockCroissant(stock);
                        } else {
                            client.afficherStockDecroissant(stock);
                        }
                    } else if (cClient == 3) {
                        System.out.print("Reference : ");
                        String ref = sc.nextLine();
                        System.out.print("Nouvelle quantite : ");
                        long qte = sc.nextLong();
                        sc.nextLine();
                        client.mettreAjourQuantite(ref, qte);
                    } else if (cClient == 4) {
                        System.out.print("Reference : ");
                        String ref = sc.nextLine();
                        client.supprimerArticle(ref);
                    } else if (cClient == 5) {
                        client.finaliserCommande(stock);
                    } else if (cClient == 6) {
                        client.annulerCommande();
                    }
                }
            }
        }

        sc.close();
    }
}
            