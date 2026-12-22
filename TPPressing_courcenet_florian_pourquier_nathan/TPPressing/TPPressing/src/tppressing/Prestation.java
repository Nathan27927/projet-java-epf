 /** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe Prestation
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author natha
 */
public abstract class Prestation {
    private char categorie;
    public Prestation(char categorie){
        this.categorie = categorie;
    }
    protected int getIndiceCategorie() {
        switch (categorie) {
            case 'A': return 0;
            case 'B': return 1;
            case 'C': return 2;
            default: return 0;
        }
    }
    
    //pour lavage sechage et detachage le prix depend uniquement de la categorie du vetement, pas du type de prestation
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][getIndiceCategorie()];
    }

    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][getIndiceCategorie()];
    }

    public double detachage(double[][] tabTarifs) {
        return 0.0; 
    }
    
    //le prix total change selon le type de prestation (Express, Standard ou Intensive).
    public abstract double nettoyage(double[][] tabTarifs);
    
    //l'ecriture de la categorie dans le fichier est commune a toutes les prestations.
    public String versFichier() {
        return "" + categorie;
    }
    
    //l'affichage de la categorie est commun a toutes les prestations.
    public String toString(){
        return "[ categorie: "+categorie+"]";
    }    
}


