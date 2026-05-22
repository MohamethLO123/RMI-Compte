package server;

import common.CompteInterf;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class CompteImpl extends UnicastRemoteObject implements CompteInterf {

    private String titulaire;
    private float solde;
    private List<String> historique;

    public CompteImpl(String titulaire) throws RemoteException {
        super();
        this.titulaire = titulaire;
        this.solde = 0;
        this.historique = new ArrayList<>();
    }

    public String getTitulaire() {
        return titulaire;
    }

    public float getSolde() {
        return solde;
    }

    public void deposer(float montant) {
        solde += montant;
        historique.add("Dépôt : " + montant);
    }

    public void retirer(float montant) {
        solde -= montant;
        historique.add("Retrait : " + montant);
    }

    public List<String> historique() {
        return historique;
    }
}
