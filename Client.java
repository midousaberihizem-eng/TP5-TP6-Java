package heritage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(String nom, int age, String telephone) {
        super(nom, age, telephone);
        panier = new ArrayList<>();
    }

    public Client(String nom, int age, String telephone, ArrayList<Element> panier) {
        super(nom, age, telephone);
        this.panier = panier == null ? new ArrayList<>() : panier;
    }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier == null ? new ArrayList<>() : panier;
    }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) return e;
        }
        return null;
    }

    public Article trouverArticle(Stock stock, String reference) {
        Element e = stock.trouverElement(reference);
        return e == null ? null : e.getArticle();
    }

    public boolean ajouterAuPanier(Stock stock, String reference, int quantite) {
        if (stock == null || quantite <= 0) return false;
        Element disponible = stock.trouverElement(reference);
        if (disponible == null || disponible.getQuantite() < quantite) return false;

        Element dansPanier = trouverArticle(reference);
        int nouvelleQuantite = quantite + (dansPanier == null ? 0 : dansPanier.getQuantite());
        if (nouvelleQuantite > disponible.getQuantite()) return false;

        if (dansPanier == null) panier.add(new Element(disponible.getArticle(), quantite));
        else dansPanier.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean mettreAjourQuantite(String reference, int nouvelleQuantite) {
        Element element = trouverArticle(reference);
        if (element == null || nouvelleQuantite <= 0) return false;
        element.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element element = trouverArticle(reference);
        return element != null && panier.remove(element);
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        StringBuilder resultat = new StringBuilder(super.toString());
        resultat.append(System.lineSeparator()).append("Panier :").append(System.lineSeparator());
        if (panier.isEmpty()) resultat.append("Le panier est vide.");
        else for (Element e : panier) resultat.append(e).append(System.lineSeparator());
        return resultat.toString();
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    private double genererFacture() {
        double total = 0;
        StringBuilder facture = new StringBuilder("Article\tQuantité\tPrix unitaire\tSous-total\n");
        for (Element e : panier) {
            double sousTotal = e.getPrixArticle() * e.getQuantite();
            total += sousTotal;
            facture.append(e.getReferenceArticle()).append("\t")
                   .append(e.getQuantite()).append("\t")
                   .append(e.getPrixArticle()).append("\t")
                   .append(sousTotal).append("\n");
        }
        facture.append("----------------------------------------\nTotal : ").append(total).append(" TND\n");

        File dossier = new File("factures");
        if (!dossier.exists()) dossier.mkdirs();
        File fichier = new File(dossier, "Facture_" + idFacture + ".txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fichier))) {
            writer.write(facture.toString());
        } catch (IOException e) {
            System.out.println("Erreur lors de la création de la facture : " + e.getMessage());
        }
        idFacture++;
        return total;
    }

    public boolean finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return false;
        }

        for (Element e : panier) {
            Element disponible = stock.trouverElement(e.getReferenceArticle());
            if (disponible == null || disponible.getQuantite() < e.getQuantite()) {
                System.out.println("Stock insuffisant pour l'article : " + e.getReferenceArticle());
                return false;
            }
        }

        double total = genererFacture();
        for (Element e : panier) {
            Element disponible = stock.trouverElement(e.getReferenceArticle());
            disponible.setQuantite(disponible.getQuantite() - e.getQuantite());
            if (disponible.getQuantite() == 0) stock.getArticleList().remove(disponible);
        }
        System.out.println("Commande finalisée. Total à payer : " + total + " TND");
        System.out.println("Facture enregistrée dans le dossier factures.");
        panier.clear();
        return true;
    }
}
