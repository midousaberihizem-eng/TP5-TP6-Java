package heritage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList == null ? new ArrayList<>() : articleList;
    }

    public ArrayList<Element> getArticleList() { return articleList; }
    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = articleList == null ? new ArrayList<>() : articleList;
    }

    public int getArticleNb() { return articleList.size(); }

    public Element trouverElement(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) return e;
        }
        return null;
    }

    public boolean ajouterElement(Article article, int quantite) {
        if (article == null || quantite <= 0) return false;
        Element existant = trouverElement(article.getReference());
        if (existant != null) {
            existant.setQuantite(existant.getQuantite() + quantite);
        } else {
            articleList.add(new Element(article, quantite));
        }
        return true;
    }

    public boolean supprimerElement(String reference) {
        Element e = trouverElement(reference);
        return e != null && articleList.remove(e);
    }

    public String toString(Element[] articleTable) {
        StringBuilder description = new StringBuilder();
        for (Element element : articleTable) description.append(element).append(System.lineSeparator());
        return description.toString();
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = articleList.toArray(new Element[0]);
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        if (articleList.isEmpty()) {
            System.out.println("Le stock est vide.");
            return;
        }
        System.out.println(toString(filtrerPrix()));
    }

    public void afficherDecroissant() {
        if (articleList.isEmpty()) {
            System.out.println("Le stock est vide.");
            return;
        }
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }

    @Override
    public String toString() {
        if (articleList.isEmpty()) return "Le stock est vide.";
        return toString(articleList.toArray(new Element[0]));
    }
}
