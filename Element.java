public class Element {

    private Article article;
    private long quantite;

    
    public Element(Article article, long quantite) {
        this.article = article;
        this.quantite = quantite;
    }

    
    public Element(String nom, double prix, long quantite) {
        this.article = new Article(nom, prix);
        this.quantite = quantite;
    }


    public Article getArticle() {
        return article;
    }

    public long getQuantite() {
        return quantite;
    }

    public String getReferenceArticle() {
        return (article != null) ? article.getReference() : null;
    }

    public String getNomArticle() {
        return (article != null) ? article.getNom() : null;
    }

    public double getPrixArticle() {
        return (article != null) ? article.getPrix() : 0.0;
    }

   
    public void setArticle(Article article) {
        this.article = article;
    }

    
    public void setQuantite(long quantite) {
        this.quantite = quantite;
    }

    
    public void incrementerQuantite(long delta) {
        if (delta > 0) {
            this.quantite += delta;
        }
    }

    
    public void decrementerQuantite(long delta) {
        if (delta > 0) {
            this.quantite = Math.max(0L, this.quantite - delta);
        }
    }

    
    public void modifier(String nouveauNom, double nouveauPrix, long nouvelleQuantite) {
        this.article = new Article(nouveauNom, nouveauPrix);
        this.quantite = nouvelleQuantite;
    }

    
    public boolean equals(String reference) {
        if (reference == null || this.article == null || this.article.getReference() == null) {
            return false;
        }
        return this.article.getReference().equals(reference);
    }

   
    public boolean equals(Article autreArticle) {
        if (autreArticle == null || this.article == null) {
            return false;
        }
        if (this.article == autreArticle) {
            return true;
        }
        String ref1 = this.article.getReference();
        String ref2 = autreArticle.getReference();
        return ref1 != null && ref1.equals(ref2);
    }

    
    @Override
    public String toString() {
        String infoArticle = (article != null) ? article.toString() : "null";
        return "Element [" + infoArticle + ", quantite=" + quantite + "]";
    }
}
