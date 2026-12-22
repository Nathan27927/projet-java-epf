/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe PrestationIntensive
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author natha
 */
public class PrestationIntensive extends PrestationStandard {
    private int typeTache;
    private static final double[] MAJORATIONS = {1.1,1.2,1.3,1.4}; 
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache = typeTache;
    }
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * MAJORATIONS[typeTache - 1];
    }

    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * MAJORATIONS[typeTache - 1];
    }
    public String toString(){
        return "Prestation Intensive [type tache: " + typeTache + "] (" + super.toString() + ")";
    }
    
    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
}
