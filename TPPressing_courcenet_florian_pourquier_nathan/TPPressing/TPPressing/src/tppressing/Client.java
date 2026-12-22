/** Nathan Pourquier & Florian Courcenet
 * TDA-A
 * 13/11/2026
 * Classe Client
 * /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/**
 *
 * @author natha
 */
public class Client {

    private String nom;
    private String tel;
    private String email;

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
    }

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

    public String versFichier() {
        if (email == null) {
            return nom + " : " + tel;
        } else {
            return nom + " : " + tel + " : " + email;
        }
    }

    public String toString() {
        return "[ nom: " + nom + ", tel: " + tel + ", email: " + email + "]";
    }

    public boolean placerApres(Client autre) {
        if (nom.compareTo(autre.nom) > 0) {
            return true;
        } else if (nom.compareTo(autre.nom) < 0) {
            return false;
        } else {
            if (tel.compareTo(autre.tel) > 0) {
                return true;
            } else {
                return false;
            }

        }

    }
}
