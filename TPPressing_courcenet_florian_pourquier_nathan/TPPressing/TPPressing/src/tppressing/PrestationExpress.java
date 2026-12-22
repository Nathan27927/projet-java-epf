/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe PrestationExpress
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author natha
 */
public class PrestationExpress extends Prestation {
    private boolean repassage;
    public PrestationExpress(char categorie,boolean repassage){
        super(categorie);
        this.repassage = repassage;
    }
    public double nettoyage(double[][] tabTarifs) {
        double prix = lavage(tabTarifs) + sechage(tabTarifs);
        if (repassage) {
            prix += tabTarifs[3][getIndiceCategorie()];
        }
        return prix;
    }
    
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }
    
    public String toString(){
        return "Prestation Express " + super.toString() + " [repassage: " + repassage + "]";
    }
}
