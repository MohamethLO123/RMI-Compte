package common;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface CompteInterf extends Remote {

    String getTitulaire() throws RemoteException;

    float getSolde() throws RemoteException;

    void deposer(float montant) throws RemoteException;

    void retirer(float montant) throws RemoteException;

    List<String> historique() throws RemoteException;
}
