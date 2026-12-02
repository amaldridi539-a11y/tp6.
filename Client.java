import java.util.ArrayList;

public class Client extends Personne {

    private ArrayList<Element> panier;
    private int numFacture = 1;

    public Client(String nom, int age, String telephone, ArrayList<Element> panier) {
        super(nom, age, telephone);
        this.panier = panier;
    }

    public Client(String nom, int age, String telephone) {
        super(nom, age, telephone);
        this.panier = new ArrayList<>();
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }

    public Element trouverArticle(String reference) {
        for (Element elem : panier) {
            if (elem.getReferenceArticle().equals(reference)) {
                return elem;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, long quantiteSouhaitee) {
        Element elemStock = stock.trouverArticle(reference);
        if (elemStock == null) {
            System.out.println("Article introuvable dans le stock.");
            return;
        }
        if (elemStock.getQuantite() < quantiteSouhaitee) {
            System.out.println("Quantite insuffisante en stock.");
            return;
        }

        Element existant = trouverArticle(reference);
        if (existant != null) {
            existant.incrementerQuantite(quantiteSouhaitee);
        } else {
            panier.add(new Element(elemStock.getArticle(), quantiteSouhaitee));
        }
    }

    public void mettreAjourQuantite(String reference, long nouvelleQuantite) {
        Element elem = trouverArticle(reference);
        if (elem != null) {
            if (nouvelleQuantite <= 0) {
                panier.remove(elem);
            } else {
                elem.setQuantite(nouvelleQuantite);
            }
        }
    }

    public void supprimerArticle(String reference) {
        Element elem = trouverArticle(reference);
        if (elem != null) {
            panier.remove(elem);
        }
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        String texte = super.toString() + "\nPanier :\n";
        if (panier.isEmpty()) {
            texte += "Panier vide\n";
        } else {
            for (Element elem : panier) {
                texte += elem.toString() + "\n";
            }
        }
        return texte;
    }

    public void afficherMonPanier() {
        System.out.println(this.toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public double genererFacture() {
        double total = 0;
        String nomFacture = "Facture" + getNom() + " "+ numFacture;
        numFacture++;

        System.out.println( nomFacture );
        System.out.println("Client : " + getNom() + " | Tel : " + getTelephone());
        for (Element elem : panier) {
            total += elem.getPrixArticle() * elem.getQuantite();
            System.out.println(elem.toString());
        }
        System.out.println("Total : " + total);
        
        return total;
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Panier vide.");
            return;
        }

        for (Element elem : panier) {
            stock.decrementerQuantiteArticle(elem.getReferenceArticle(), elem.getQuantite());
        }

        double total = genererFacture();
        System.out.println("Total de l'achat : " + total);
        panier.clear();
    }
}
