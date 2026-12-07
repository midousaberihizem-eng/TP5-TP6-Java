package heritage;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(String nom, int age, String telephone) {
        super(nom, age, telephone);
        this.stock = new Stock();
    }

    public Administrateur(String nom, int age, String telephone, Stock stock) {
        super(nom, age, telephone);
        this.stock = stock == null ? new Stock() : stock;
    }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock == null ? new Stock() : stock; }

    public void ajouterArticle(Article article, int quantite) {
        if (stock.ajouterElement(article, quantite))
            System.out.println("Article ajouté au stock.");
        else
            System.out.println("Ajout impossible : vérifiez l'article et la quantité.");
    }

    public void ajouterArticle(AppareilInformatique article, int quantite) { ajouterArticle((Article) article, quantite); }
    public void ajouterArticle(ComposantStockage article, int quantite) { ajouterArticle((Article) article, quantite); }
    public void ajouterArticle(Peripheriques article, int quantite) { ajouterArticle((Article) article, quantite); }

    public boolean modifierArticle(String reference, String nom, double prix, int quantite) {
        Element element = stock.trouverElement(reference);
        if (element == null || prix < 0 || quantite < 0) return false;
        element.getArticle().setNom(nom);
        element.getArticle().setPrix(prix);
        element.setQuantite(quantite);
        if (quantite == 0) stock.getArticleList().remove(element);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        return stock.supprimerElement(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return super.toString() + System.lineSeparator() + "Stock :" + System.lineSeparator() + stock;
    }
}
