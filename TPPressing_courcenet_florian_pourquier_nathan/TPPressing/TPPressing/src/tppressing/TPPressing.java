/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Main/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Projet TPPressing - Florian Courcenet & Nathan Pourquier
// Version finale validee pour le rendu GitHub

package tppressing;

import java.io.IOException;
import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author natha
 */
public class TPPressing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        
        //Partie 1
        
        
        /*Client c1, c2, c3;
        c1 = new Client("Nathan", "0789043002");
        System.out.println("1er Client = " + c1);
        System.out.println(c1.toString());
        c2 = new Client("Florian", "0756742002");
        System.out.println("2e Client = " + c2); 
        c3 = new Client("FLorian", "0756772005");
        System.out.println("3e Client = " + c3);
        System.out.println(c2.placerApres(c3));
        System.out.println(c1.toString());*/

        double[][] tabTarifs = {
            {8, 12, 16},
            {4, 4.20, 4.40},
            {3, 4.50, 5.25},
            {5, 5, 8}
        };

        Etablissement monEtab = new Etablissement("Pressing EPF", tabTarifs);
        
        /*monEtab.ajouter("toto", "0699999999");
        monEtab.ajouter("titi", "...", "titi@epfedu.fr");
        monEtab.ajouter("...", "...");
        monEtab.versFichiersClients();
        
        //test antidoublon
        System.out.println("\n--- Test ajout doublon ---");
        monEtab.ajouter("toto", "0699999999");*/
        
        
        
        
        
        //Partie 2
        
        /*Etablissement etabTestFichier = new Etablissement("Test Fichier", tabTarifs);
        etabTestFichier.depuisFichierClients();
        System.out.println("\n--- Contenu recharge² depuis le fichier ---");
        etabTestFichier.afficher();
        
        Client clientTrouve = monEtab.rechercher("toto", "0699999999");
        System.out.println("\nClient trouve : " + clientTrouve);
        System.out.println("Client inconnu : " + monEtab.rechercher("inconnu", "0600000000"));
        
        double prixExpress = monEtab.ajouter(clientTrouve, 'A', true);   
        double prixStandard = monEtab.ajouter(clientTrouve, 'B');        
        double prixIntensive = monEtab.ajouter(clientTrouve, 'C', 2);   
        
        System.out.println("\nPrix Express : " + prixExpress);
        System.out.println("Prix Standard : " + prixStandard);
        System.out.println("Prix Intensive : " + prixIntensive);
        
        System.out.println("\n--- Etat de monEtab ---");
        monEtab.afficher();
        
        for (int i = 0; i < 10; i++) {
            monEtab.ajouter("Client" + i, "060000000" + i);
            monEtab.ajouter(clientTrouve, 'A');
        }
        System.out.println("\n--- Après test de saturation (max 10) ---");
        monEtab.afficher();*/
        
        // 1. Chargement des donnees si les fichiers existent deja (clients avant depots)
        File fClients = new File("FichierClients.txt");
        if (fClients.exists()) {
            monEtab.depuisFichierClients();
        }
        File fDepots = new File("FichierDepots.txt");
        if (fDepots.exists()) {
            monEtab.depuisFichierDepots();
        }
        
        // 2. Menu interactif
        Scanner sc = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n========= MENU PRESSING =========");
            System.out.println("1 - Afficher les clients et les depots");
            System.out.println("2 - Deposer des vetements");
            System.out.println("3 - Retirer des vetements");
            System.out.println("4 - Lister les depots d'une date");
            System.out.println("5 - Lister les depots d'un client sur une periode");
            System.out.println("0 - Sauvegarder et quitter");
            System.out.print("Votre choix : ");
            choix = Integer.parseInt(sc.nextLine());

            if (choix == 1) {
                monEtab.afficher();
            } else if (choix == 2) {
                monEtab.deposer();
            } else if (choix == 3) {
                monEtab.retirer();
            } else if (choix == 4) {
                System.out.print("Date recherchee (format AAAA-MM-JJ) : ");
                LocalDate date = LocalDate.parse(sc.nextLine());
                monEtab.lister(date);
            } else if (choix == 5) {
                System.out.print("Nom du client : ");
                String nom = sc.nextLine();
                System.out.print("Telephone du client : ");
                String tel = sc.nextLine();
                System.out.print("Date de debut (AAAA-MM-JJ) : ");
                LocalDate dateDeb = LocalDate.parse(sc.nextLine());
                System.out.print("Date de fin (AAAA-MM-JJ) : ");
                LocalDate dateFin = LocalDate.parse(sc.nextLine());
                monEtab.lister(nom, tel, dateDeb, dateFin);
            } else if (choix == 0) {
                monEtab.versFichierClients();
                monEtab.versFichierDepots();
                System.out.println("Donnees sauvegardees. Au revoir !");
            } else {
                System.out.println("Choix invalide.");
            }
        }
    }
    
}
