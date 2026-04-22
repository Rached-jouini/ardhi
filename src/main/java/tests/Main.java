package tests;

import utils.MyDataBase;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        // On essaie de récupérer l'instance unique
        System.out.println("Lancement du test de connexion...");

        Connection c = MyDataBase.getInstance().getConnection();

        // Vérification finale
        if (c != null) {
            System.out.println("✅ TEST RÉUSSI : Java est bien lié à MySQL !");
        } else {
            System.out.println("❌ TEST ÉCHOUÉ : La connexion est nulle.");
        }
    }
}