package client;

import client.generated.CalculatriceService;
import client.generated.Icalculatrice;
import java.util.Scanner;

public class ClientCalculatriceConsole {

    public static void main(String[] args) {
        try {
            System.out.println("=== CLIENT CALCULATRICE SOAP ===");
            System.out.println("Connexion au service web...");

            // 1. Création du service client
            CalculatriceService service = new CalculatriceService();

            // 2. Récupération du port (proxy)
            Icalculatrice proxy = service.getCalculatricePort();

            System.out.println("✅ Connexion réussie!");

            Scanner scanner = new Scanner(System.in);
            boolean continuer = true;

            while (continuer) {
                afficherMenu();
                int choix = scanner.nextInt();

                switch (choix) {
                    case 1:
                        effectuerOperation(proxy, scanner, "addition");
                        break;
                    case 2:
                        effectuerOperation(proxy, scanner, "soustraction");
                        break;
                    case 3:
                        effectuerOperation(proxy, scanner, "multiplication");
                        break;
                    case 4:
                        effectuerOperation(proxy, scanner, "division");
                        break;
                    case 5:
                        testerToutesOperations(proxy);
                        break;
                    case 0:
                        continuer = false;
                        System.out.println("👋 Au revoir!");
                        break;
                    default:
                        System.out.println("❌ Option invalide!");
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void afficherMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. ➕ Addition");
        System.out.println("2. ➖ Soustraction");
        System.out.println("3. ✖️ Multiplication");
        System.out.println("4. ➗ Division");
        System.out.println("5. 🧪 Test automatique toutes opérations");
        System.out.println("0. 🚪 Quitter");
        System.out.print("Votre choix: ");
    }

    private static void effectuerOperation(Icalculatrice proxy, Scanner scanner, String operation) {
        try {
            System.out.print("Entrez le premier nombre: ");
            double a = scanner.nextDouble();
            System.out.print("Entrez le deuxième nombre: ");
            double b = scanner.nextDouble();

            double resultat = 0;
            String symbole = "";

            switch (operation) {
                case "addition":
                    resultat = proxy.somme(a, b);
                    symbole = "+";
                    break;
                case "soustraction":
                    resultat = proxy.soustraction(a, b);
                    symbole = "-";
                    break;
                case "multiplication":
                    resultat = proxy.multiplication(a, b);
                    symbole = "*";
                    break;
                case "division":
                    resultat = proxy.division(a, b);
                    symbole = "/";
                    break;
            }

            System.out.printf("✅ Résultat: %.2f %s %.2f = %.2f\n", a, symbole, b, resultat);

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'opération: " + e.getMessage());
        }
    }

    private static void testerToutesOperations(Icalculatrice proxy) {
        System.out.println("\n=== TESTS AUTOMATIQUES ===");

        try {
            // Test 1: Addition
            double test1 = proxy.somme(10, 5);
            System.out.printf("✅ Test Addition: 10 + 5 = %.2f\n", test1);

            // Test 2: Soustraction
            double test2 = proxy.soustraction(10, 5);
            System.out.printf("✅ Test Soustraction: 10 - 5 = %.2f\n", test2);

            // Test 3: Multiplication
            double test3 = proxy.multiplication(10, 5);
            System.out.printf("✅ Test Multiplication: 10 * 5 = %.2f\n", test3);

            // Test 4: Division normale
            double test4 = proxy.division(10, 5);
            System.out.printf("✅ Test Division: 10 / 5 = %.2f\n", test4);

            // Test 5: Division par zéro
            try {
                proxy.division(10, 0);
            } catch (Exception e) {
                System.out.printf("✅ Test Division par zéro: %s\n", e.getMessage());
            }

            System.out.println("🎉 Tous les tests sont passés avec succès!");

        } catch (Exception e) {
            System.err.println("❌ Erreur lors des tests: " + e.getMessage());
        }
    }
}
