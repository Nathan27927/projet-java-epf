/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe Depot
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author natha
 */
public class Etablissement {

    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private int compteurDepots = 0;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 10;
    private static final int MAX_DEPOTS = 10;

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }

    public void afficher() {
        System.out.println("Etablissement : " + nom + " (" + nbreClients + " clients, " + nbreDepots + " depots)");
        System.out.println("--- Liste des clients ---");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("--- Liste des depôts ---");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
    }
    private void insererClientTrie(Client cl) {
        if (nbreClients == 0) {
            tabClients[0] = cl;
        } else {
            int i = nbreClients - 1;
            while (i >= 0 && !cl.placerApres(tabClients[i])) {
                tabClients[i + 1] = tabClients[i];
                i--;
            }
            tabClients[i + 1] = cl;
        }
        nbreClients++;
    }

    public Client ajouter(String nom, String tel) {
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            System.out.println("Ce client existe deja.");
            return existant; 
        }
        if (nbreClients >= MAX_CLIENTS) {
            System.out.println("Capacite maximale de clients atteinte.");
            return null;
        }
        Client cl = new Client(nom, tel);
        insererClientTrie(cl);
        return cl;
    }
    public Client ajouter(String nom, String tel, String email) {
        Client existant = rechercher(nom, tel);
        if (existant != null) {
            System.out.println("Ce client existe deja.");
            return existant; 
        }
        if (nbreClients >= MAX_CLIENTS) {
            System.out.println("Capacite maximale de clients atteinte.");
            return null;
        }
        Client cl = new Client(nom, tel, email);
        insererClientTrie(cl);
        return cl;
    }
    
    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }
    
     private double enregistrerDepot(Client client, Prestation prest) {
        if (nbreDepots >= MAX_DEPOTS) {
            System.out.println("Capacite maximale de depôts atteinte.");
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime maintenant = LocalDateTime.now();
        compteurDepots++;
        Depot d = new Depot(compteurDepots, client, prest, prix, maintenant);

        int i = nbreDepots - 1;
        while (i >= 0 && d.getDateD().isBefore(tabDepots[i].getDateD())) {
            tabDepots[i + 1] = tabDepots[i];
            i--;
        }
        tabDepots[i + 1] = d;
        nbreDepots++;
        return prix;
    }
     
    public double ajouter(Client client, char categorie, boolean repassage) {
        PrestationExpress prest = new PrestationExpress(categorie, repassage);
        return enregistrerDepot(client, prest);
    }

    public double ajouter(Client client, char categorie) {
        PrestationStandard prest = new PrestationStandard(categorie);
        return enregistrerDepot(client, prest);
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        PrestationIntensive prest = new PrestationIntensive(categorie, typeTache);
        return enregistrerDepot(client, prest);
    }
    
    
    //PARTIE 2
    
    public void deposer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Telephone du client : ");
        String tel = sc.nextLine();

        Client cl = rechercher(nom, tel);
        if (cl == null) {
            System.out.println("Nouveau client. Souhaitez-vous renseigner un email ? (o/n) : ");
            String rep = sc.nextLine();
            if (rep.equalsIgnoreCase("o")) {
                System.out.print("Email : ");
                String email = sc.nextLine();
                cl = ajouter(nom, tel, email);
            } else {
                cl = ajouter(nom, tel);
            }
        }
        if (cl == null) {
            return;
        }

        String continuer = "o";
        while (continuer.equalsIgnoreCase("o")) {
            System.out.print("Categorie du vetement (A, B ou C) : ");
            char cat = sc.nextLine().toUpperCase().charAt(0);

            System.out.println("Type de prestation : 1 - Express | 2 - Standard | 3 - Intensive");
            int choix = Integer.parseInt(sc.nextLine());

            double prix = 0;
            if (choix == 1) {
                System.out.print("Avec repassage ? (true/false) : ");
                boolean repassage = Boolean.parseBoolean(sc.nextLine());
                prix = ajouter(cl, cat, repassage);
            } else if (choix == 2) {
                prix = ajouter(cl, cat);
            } else if (choix == 3) {
                System.out.print("Type de tache (1: sueur, 2: vin, 3: graisse, 4: encre) : ");
                int tache = Integer.parseInt(sc.nextLine());
                prix = ajouter(cl, cat, tache);
            }

            if (prix != -1) {
                System.out.println("Depot enregistre ! Prix de la prestation : " + prix + " euros.");
            }

            System.out.print("Deposer un autre vetement pour ce client ? (o/n) : ");
            continuer = sc.nextLine();
        }
    }

    public void retirer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Telephone du client : ");
        String tel = sc.nextLine();

        Client cl = rechercher(nom, tel);
        if (cl == null) {
            System.out.println("Client introuvable.");
            return;
        }

        boolean trouve = false;
        System.out.println("--- Vetements a recuperer pour " + nom + " ---");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == cl && tabDepots[i].getDateR() == null) {
                System.out.println(tabDepots[i]);
                tabDepots[i].retirer();
                trouve = true;
            }
        }

        if (trouve) {
            System.out.println("La recuperation de ces vetements a bien ete enregistree.");
        } else {
            System.out.println("Aucun vetement en attente de recuperation pour ce client.");
        }
    }
    
    public void lister(LocalDate dateD) {
        System.out.println("--- Depots effectues le " + dateD + " ---");
        boolean trouve = false;
        for (int i = 0; i < nbreDepots; i++) {
            // toLocalDate() supprime l'heure pour comparer uniquement la date (AAAA-MM-JJ)
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun depot effectue a cette date.");
        }
    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client cl = rechercher(nom, tel);
        if (cl == null) {
            System.out.println("Client introuvable.");
            return;
        }
        System.out.println("--- Depots de " + nom + " entre le " + dateDeb + " et le " + dateFin + " ---");
        boolean trouve = false;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == cl) {
                LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();
                // Entre dateDeb et dateFin incluses = pas avant dateDeb ET pas apres dateFin
                if (!dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                    System.out.println(tabDepots[i]);
                    trouve = true;
                }
            }
        }
        if (!trouve) {
            System.out.println("Aucun depot trouve pour ce client sur cette periode.");
        }
    }

    private static final String FICH_CLIENTS = "FichierClients.txt";

    public void versFichierClients() throws IOException {
        FileWriter fich = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            Client c = tabClients[i];
            String ligne = c.versFichier ();
            fich.write(ligne + System.lineSeparator());//ecriture dans le fichier
        }
        fich.close();
    }
    
    public void depuisFichierClients() throws FileNotFoundException, IOException{
        FileReader fich = new FileReader(FICH_CLIENTS); //ouverture du fichier en lecture
        BufferedReader br = new BufferedReader(fich);
        String ligne = br.readLine();
        while(ligne != null){
            String[] tab = ligne.split(" : ");
            Client c;
            if (tab.length == 2) {
                c = new Client(tab[0], tab[1]);
            } else {
                c = new Client(tab[0], tab[1], tab[2]);
            }
            tabClients[nbreClients] = c;
            nbreClients++;
            ligne = br.readLine();
        }
        fich.close(); 
    } 
    
    
    
    
    private static final String FICH_DEPOTS = "FichierDepots.txt";
    
    public void versFichierDepots() throws IOException {
        FileWriter fich = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String ligne = tabDepots[i].versFichier();
            fich.write(ligne + System.lineSeparator());
        }
        fich.close();
    }

    public void depuisFichierDepots() throws FileNotFoundException, IOException {
        FileReader fich = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fich);
        String ligne1 = br.readLine();
        while (ligne1 != null) {
            String ligne2 = br.readLine();
            String ligne3 = br.readLine();

            String[] tab1 = ligne1.split(" : ");
            int num = Integer.parseInt(tab1[0]);
            LocalDateTime dateD = LocalDateTime.parse(tab1[1]);
            LocalDateTime dateR = null;
            if (tab1.length == 3) {
                dateR = LocalDateTime.parse(tab1[2]);
            }

            String[] tab2 = ligne2.split(" : ");
            Client cl = rechercher(tab2[0], tab2[1]);
            if (cl == null) {
                if (tab2.length == 2) {
                    cl = ajouter(tab2[0], tab2[1]);
                } else {
                    cl = ajouter(tab2[0], tab2[1], tab2[2]);
                }
            }

            String[] tab3 = ligne3.split(" : ");
            char cat = tab3[0].charAt(0);
            Prestation prest;
            double prix;

            if (tab3.length == 2) {
                prest = new PrestationStandard(cat);
                prix = Double.parseDouble(tab3[1]);
            } else {
                if (tab3[1].equals("true") || tab3[1].equals("false")) {
                    boolean repassage = Boolean.parseBoolean(tab3[1]);
                    prest = new PrestationExpress(cat, repassage);
                } else {
                    int typeTache = Integer.parseInt(tab3[1]);
                    prest = new PrestationIntensive(cat, typeTache);
                }
                prix = Double.parseDouble(tab3[2]);
            }

            Depot d = new Depot(num, cl, prest, prix, dateD, dateR);
            tabDepots[nbreDepots] = d;
            nbreDepots++;
            if (num > compteurDepots) {
                compteurDepots = num;
            }

            ligne1 = br.readLine();
        }
        fich.close();
    }
}
               