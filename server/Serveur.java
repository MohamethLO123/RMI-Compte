package server;

import common.CompteInterf;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class Serveur {

    public static void main(String[] args) {
        try {
            // 1. Création de l'objet distant (déjà exporté automatiquement)
            CompteInterf compte = new CompteImpl("Bob");

            // 2. Accès au registre RMI
            Registry registry = LocateRegistry.getRegistry();

            // 3. Enregistrement
            registry.rebind("CompteBob", compte);

            System.out.println("✅ Serveur prêt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
