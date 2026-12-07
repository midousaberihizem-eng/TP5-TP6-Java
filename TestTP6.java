package heritage;

import java.util.Scanner;

public class TestTP6 {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur("Admin", 30, "12345678", stock);
        Client client = new Client("Client", 20, "98765432");

        int choix;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 - Gérant");
            System.out.println("1 - Client");
            System.out.println("2 - Quitter");
            choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 0: menuGerant(gerant); break;
                case 1: menuClient(client, stock); break;
                case 2: System.out.println("Au revoir."); break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 2);
        sc.close();
    }

    private static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n===== MENU GÉRANT =====");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Modifier un article");
            System.out.println("2 - Supprimer un article");
            System.out.println("3 - Afficher le stock");
            System.out.println("4 - Retour au menu principal");
            choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 0: ajouterArticle(gerant); break;
                case 1:
                    String refMod = lireTexte("Référence de l'article : ");
                    String nom = lireTexte("Nouveau nom : ");
                    double prix = lireDouble("Nouveau prix : ");
                    int qte = lireEntier("Nouvelle quantité : ");
                    System.out.println(gerant.modifierArticle(refMod, nom, prix, qte)
                            ? "Article modifié." : "Article introuvable ou valeurs invalides.");
                    break;
                case 2:
                    String refSup = lireTexte("Référence de l'article à supprimer : ");
                    System.out.println(gerant.supprimerArticle(refSup)
                            ? "Article supprimé." : "Article introuvable.");
                    break;
                case 3: gerant.afficherStock(); break;
                case 4: break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 4);
    }

    private static void ajouterArticle(Administrateur gerant) {
        System.out.println("\nCatégorie : 0 Composant stockage | 1 Périphérique | 2 Mobile | 3 Ordinateur de bureau | 4 Ordinateur portable");
        int type = lireEntier("Votre choix : ");
        int id = lireEntier("ID : ");
        String nom = lireTexte("Nom : ");
        String reference = lireTexte("Référence : ");
        double prix = lireDouble("Prix : ");
        int quantite = lireEntier("Quantité : ");
        Article article;

        switch (type) {
            case 0:
                int capacite = lireEntier("Capacité (Go) : ");
                article = new ComposantStockage(id, nom, reference, prix, capacite);
                break;
            case 1:
                String technologie = lireTexte("Technologie de connexion : ");
                String interfacePC = lireTexte("Interface avec ordinateur : ");
                article = new Peripheriques(id, nom, reference, prix, technologie, interfacePC);
                break;
            case 2:
                article = creerMobile(id, nom, reference, prix);
                break;
            case 3:
                article = creerBureau(id, nom, reference, prix);
                break;
            case 4:
                article = creerPortable(id, nom, reference, prix);
                break;
            default:
                System.out.println("Catégorie invalide.");
                return;
        }
        gerant.ajouterArticle(article, quantite);
    }

    private static SystemeExploitation lireSysteme() {
        SystemeExploitation[] valeurs = SystemeExploitation.values();
        System.out.println("Système :");
        for (int i = 0; i < valeurs.length; i++) System.out.println(i + " - " + valeurs[i]);
        int choix = lireEntier("Votre choix : ");
        if (choix < 0 || choix >= valeurs.length) return SystemeExploitation.Windows;
        return valeurs[choix];
    }

    private static Mobile creerMobile(int id, String nom, String ref, double prix) {
        double resolution = lireDouble("Résolution écran : ");
        String processeur = lireTexte("Processeur : ");
        long ram = lireLong("RAM : ");
        SystemeExploitation os = lireSysteme();
        double arriere = lireDouble("Caméra arrière : ");
        double frontale = lireDouble("Caméra frontale : ");
        int sim = lireEntier("Nombre de SIM : ");
        long batterie = lireLong("Capacité batterie : ");
        return new Mobile(id, nom, ref, prix, resolution, processeur, ram, os, arriere, frontale, sim, batterie);
    }

    private static OrdinateurDeBureau creerBureau(int id, String nom, String ref, double prix) {
        double resolution = lireDouble("Résolution écran : ");
        String processeur = lireTexte("Processeur : ");
        long ram = lireLong("RAM : ");
        SystemeExploitation os = lireSysteme();
        long disque = lireLong("Disque dur : ");
        String carte = lireTexte("Carte graphique : ");
        String alimentation = lireTexte("Alimentation : ");
        return new OrdinateurDeBureau(id, nom, ref, prix, resolution, processeur, ram, os, disque, carte, alimentation);
    }

    private static OrdinateurPortable creerPortable(int id, String nom, String ref, double prix) {
        double resolution = lireDouble("Résolution écran : ");
        String processeur = lireTexte("Processeur : ");
        long ram = lireLong("RAM : ");
        SystemeExploitation os = lireSysteme();
        long disque = lireLong("Disque dur : ");
        String carte = lireTexte("Carte graphique : ");
        long batterie = lireLong("Capacité batterie : ");
        return new OrdinateurPortable(id, nom, ref, prix, resolution, processeur, ram, os, disque, carte, batterie);
    }

    private static void menuClient(Client client, Stock stock) {
        System.out.println("\nBonjour cher/chère client(e)");
        int choix;
        do {
            System.out.println("\n===== MENU CLIENT =====");
            System.out.println("0 - Ajouter un article au panier");
            System.out.println("1 - Consulter mon panier");
            System.out.println("2 - Consulter les articles en stock");
            System.out.println("3 - Mettre à jour la quantité d'un article");
            System.out.println("4 - Supprimer un article du panier");
            System.out.println("5 - Finaliser la commande");
            System.out.println("6 - Annuler la commande");
            System.out.println("7 - Quitter");
            choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 0:
                    String ref = lireTexte("Référence : ");
                    int quantite = lireEntier("Quantité souhaitée : ");
                    System.out.println(client.ajouterAuPanier(stock, ref, quantite)
                            ? "Article ajouté au panier." : "Article introuvable ou quantité indisponible.");
                    break;
                case 1: client.afficherMonPanier(); break;
                case 2:
                    System.out.println("0 - Prix croissant | 1 - Prix décroissant");
                    int ordre = lireEntier("Votre choix : ");
                    if (ordre == 0) client.afficherStockCroissant(stock);
                    else if (ordre == 1) client.afficherStockDecroissant(stock);
                    else System.out.println("Choix invalide.");
                    break;
                case 3:
                    String refMaj = lireTexte("Référence : ");
                    int nouvelleQte = lireEntier("Nouvelle quantité : ");
                    System.out.println(client.mettreAjourQuantite(refMaj, nouvelleQte)
                            ? "Quantité mise à jour." : "Article introuvable ou quantité invalide.");
                    break;
                case 4:
                    String refSup = lireTexte("Référence : ");
                    System.out.println(client.supprimerArticle(refSup)
                            ? "Article supprimé du panier." : "Article introuvable dans le panier.");
                    break;
                case 5: client.finaliserCommande(stock); break;
                case 6: client.annulerCommande(); System.out.println("Panier vidé."); break;
                case 7: break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 7);
    }

    private static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Veuillez saisir un entier."); }
        }
    }

    private static long lireLong(String message) {
        while (true) {
            System.out.print(message);
            try { return Long.parseLong(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Veuillez saisir un nombre entier."); }
        }
    }

    private static double lireDouble(String message) {
        while (true) {
            System.out.print(message);
            try { return Double.parseDouble(sc.nextLine().trim().replace(',', '.')); }
            catch (NumberFormatException e) { System.out.println("Veuillez saisir un nombre."); }
        }
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }
}
