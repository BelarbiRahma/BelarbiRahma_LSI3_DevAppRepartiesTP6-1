package client;

import java.rmi.Naming;

import rmiService.IConversion;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            // i. Récupération de l'objet distant
            IConversion stub = (IConversion) Naming.lookup("rmi://localhost:1099/convertService");

            // ii. Invocation de la méthode distante
            double resultat = stub.convertirMontant(500);

            System.out.println("Résultat de conversion : 500 Euros = " + resultat + " DT");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
