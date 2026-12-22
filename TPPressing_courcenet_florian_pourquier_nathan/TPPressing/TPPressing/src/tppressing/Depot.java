/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe Depot
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

import java.time.LocalDateTime;

/**
 *
 * @author natha
 */
public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;

    public Depot (int num,Client client,Prestation prest, double prix, LocalDateTime dateD){
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }    
    
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD, LocalDateTime dateR) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = dateR;
    }
    
    
    public LocalDateTime getDateD() {
        return dateD;
    }
    public int getNum() {
        return num;
    }
    public Client getClient() {
        return client;
    }
    public LocalDateTime getDateR() {
        return dateR;
    }
    public void retirer() {
        this.dateR = LocalDateTime.now();
    } 
    
    
    
    public String toString(){
        return "[ num: "+num+", client: "+client+", prest: "+prest+", prix: "+prix+",dateD:"+dateD+"]";
    }
    

    public String versFichier() {
        String ligne1 = num + " : " + dateD;
        if (dateR != null) {
            ligne1 += " : " + dateR;
        }
        String ligne2 = client.getNom() + " : " + client.getTel();
        String ligne3 = prest.versFichier() + " : " + prix;
        return ligne1 + System.lineSeparator() + ligne2 + System.lineSeparator() + ligne3;
    }
}
