import java.util.ArrayList;
import java.util.List;

public class Stock {

    private ArrayList<Element> articleList;

    
    public Stock() {
        this.articleList = new ArrayList<>();
    }

    
    public Stock(List<Element> elements) {
        this.articleList = new ArrayList<>();
        if (elements != null) {
            this.articleList.addAll(elements);
        }
    }

   
    public Stock(List<String> noms, List<Double> prix, List<Long> quantites) {
        this.articleList = new ArrayList<>();
        if (noms != null && prix != null && quantites != null) {
            int taille = Math.min(noms.size(), Math.min(prix.size(), quantites.size()));
            for (int i = 0; i < taille; i++) {
                Article article = new Article(noms.get(i), prix.get(i));
                ajouterArticle(article, quantites.get(i));
            }
        }
    }

   
    public ArrayList<Element> getArticleList() {
        return articleList;
    }


    public int getArticleNb() {
        return articleList.size();
    }

    
    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = (articleList != null) ? articleList : new ArrayList<>();
    }

   
    public void ajouterArticle(Article article, long quantite) {
        if (article == null || quantite <= 0) {
            return;
        }
        Element existant = trouverArticle(article.getReference());
        if (existant != null) {
            existant.setQuantite(existant.getQuantite() + quantite);
        } else {
            articleList.add(new Element(article, quantite));
        }
    }


    public void ajouterArticle(String nom, double prix, long quantite) {
        if (nom == null || nom.isBlank() || quantite <= 0) {
            return;
        }
        Article article = new Article(nom, prix);
        ajouterArticle(article, quantite);
    }

  
    public Element trouverArticle(String reference) {
        if (reference == null) {
            return null;
        }
        for (Element elem : articleList) {
            if (elem.getArticle() != null && reference.equals(elem.getArticle().getReference())) {
                return elem;
            }
        }
        return null;
    }


    public boolean modifierArticle(String reference, String nouveauNom, double nouveauPrix, long nouvelleQuantite) {
        Element elem = trouverArticle(reference);
        if (elem == null || elem.getArticle() == null) {
            return false;
        }
        elem.getArticle().setNom(nouveauNom);
        elem.getArticle().setPrix(nouveauPrix);
        elem.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element elem = trouverArticle(reference);
        if (elem != null) {
            return articleList.remove(elem);
        }
        return false;
    }

    public boolean incrementerQuantiteArticle(String reference, long delta) {
        Element elem = trouverArticle(reference);
        if (elem == null || delta < 0) {
            return false;
        }
        elem.setQuantite(elem.getQuantite() + delta);
        return true;
    }


    public boolean decrementerQuantiteArticle(String reference, long delta) {
        Element elem = trouverArticle(reference);
        if (elem == null || delta < 0 || elem.getQuantite() < delta) {
            return false;
        }
        elem.setQuantite(elem.getQuantite() - delta);
        return true;
    }

    @Override
    public String toString() {
        if (articleList.isEmpty()) {
            return "Stock vide.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < articleList.size(); i++) {
            sb.append(articleList.get(i).toString());
            if (i < articleList.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
    public String toString(Element[] articleTable) {
    if (articleTable == null || articleTable.length == 0) {
        return "Stock vide.";
    }
    String articleDescription = "";
    for (int i = 0; i < articleTable.length; i++) {
        if (articleTable[i] != null) {
            articleDescription += articleTable[i].toString() + "\n";
        }
    }
    return articleDescription;
}

public Element[] filtrerPrix() {
    Element[] articleTable = new Element[getArticleNb()];
    for (int i = 0; i < getArticleNb(); i++) {
        articleTable[i] = articleList.get(i);
    }

    SortbyPrice sorter = new SortbyPrice();

    for (int i = 0; i < articleTable.length - 1; i++) {
        for (int j = i + 1; j < articleTable.length; j++) {
            if (sorter.compare(articleTable[i], articleTable[j]) > 0) {
                Element temp = articleTable[i];
                articleTable[i] = articleTable[j];
                articleTable[j] = temp;
            }
        }
    }
    return articleTable;
}

public void afficherCroissant() {
    Element[] articleTable = filtrerPrix();
    System.out.println(toString(articleTable));
}

public void afficherDecroissant() {
    Element[] articleTable = filtrerPrix();
    SortbyPrice sorter = new SortbyPrice();

    for (int i = 0; i < articleTable.length - 1; i++) {
        for (int j = i + 1; j < articleTable.length; j++) {
            if (sorter.compare(articleTable[i], articleTable[j]) < 0) {
                Element temp = articleTable[i];
                articleTable[i] = articleTable[j];
                articleTable[j] = temp;
            }
        }
    }
    System.out.println(toString(articleTable));
}
}
