public class Article {

    private static int cId = 0;

    private int id;
    private String nom;
    private String reference;
    private double prix;

    public Article(String nom, double prix) {
        cId++;
        this.id = cId;
        this.nom = nom;
        this.prix = prix;
        this.reference = genererReference(nom, this.id);
    }

    
    private String genererReference(String nomArticle, int identifiant) {
        StringBuilder sb = new StringBuilder();
        if (nomArticle != null) {
            int index = 0;
            for (int i = 0; i < nomArticle.length(); i++) {
                char c = nomArticle.charAt(i);
                if (c != ' ') {
                    if (index % 5 == 0) {
                        sb.append(c);
                    }
                    index++;
                }
            }
        }
        sb.append(identifiant);
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    
    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    
    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void modifier(String nouveauNom) {
        this.nom = nouveauNom;
        this.reference = genererReference(nouveauNom, this.id);
    }

   
    public void modifier(String nouveauNom, double nouveauPrix) {
        this.nom = nouveauNom;
        this.prix = nouveauPrix;
        this.reference = genererReference(nouveauNom, this.id);
    }

    
    @Override
    public String toString() {
        return "id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix;
    }
}
