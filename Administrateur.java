public class Administrateur extends Personne {

    private Stock stock;

    
    public Administrateur(String nom, int age, String telephone) {
        super(nom, age, telephone);
        this.stock = new Stock();
    }

    
    public Administrateur(String nom, int age, String telephone, Stock stock) {
        super(nom, age, telephone);
        this.stock = stock ;
    }

    

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock =  stock ;
    }

    
 
    public void ajouterArticle(Article article, long quantite) {
    stock.ajouterArticle(article, quantite);
}

    public void ajouterArticle(String nom, double prix, long quantite) {
    Article article = new Article(nom, prix);
    stock.ajouterArticle(article, quantite);
}
    

   
    public boolean modifierArticle(String reference, String nouveauNom, double nouveauPrix, long nouvelleQuantite) {
    if (reference == null || reference.isBlank()) {
        return false;
    }
    return stock.modifierArticle(reference, nouveauNom, nouveauPrix, nouvelleQuantite);
}

public boolean supprimerArticle(String reference) {
    if (reference == null || reference.isBlank()) {
        return false;
    }
    return stock.supprimerArticle(reference);
}

public void afficherStock() {
    System.out.println("=== Stock géré par " + getNom() + " ===");
    System.out.println(stock.toString());
}

    

    @Override
    public String toString() {
        return "Administrateur {" +
                super.toString() +
                ", stock=" + stock +
                '}';
    }
}


