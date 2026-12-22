/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe PrestationStandard
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author natha
 */
public class PrestationStandard extends Prestation{
    public PrestationStandard(char categorie){
        super(categorie);
    }
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][getIndiceCategorie()];
    }

    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs) + tabTarifs[3][getIndiceCategorie()];
    }
    public String toString(){
        return "Prestation Standard " + super.toString();
    }
    
    public String versFichier() {
        return super.versFichier();
    }
}
