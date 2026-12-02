public class SortbyPrice {

    public int compare(Element a, Element b) {
        return (int) Math.ceil(a.getPrixArticle() - b.getPrixArticle());
    }
}