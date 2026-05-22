package client;

import common.CompteInterf;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class Client {

    public static void main(String[] args) {
        try {
            // 1. Connexion au registre
            Registry registry = LocateRegistry.getRegistry("localhost");

            // 2. Recherche de l'objet distant
            CompteInterf compte =
                (CompteInterf) registry.lookup("CompteBob");

            // 3. Appels distants
            compte.deposer(100);
            compte.retirer(40);

            System.out.println("Titulaire : " + compte.getTitulaire());
            System.out.println("Solde : " + compte.getSolde());
            System.out.println("Historique : " + compte.historique());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
