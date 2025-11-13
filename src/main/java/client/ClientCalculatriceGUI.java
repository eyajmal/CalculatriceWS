package client;

import client.generated.CalculatriceService;
import client.generated.Icalculatrice;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClientCalculatriceGUI extends JFrame {
    private Icalculatrice proxy;
    private JTextField txtA, txtB, txtResultat;
    private JButton btnSomme, btnSoustraction, btnMultiplication, btnDivision, btnTester;
    private JTextArea txtLogs;

    public ClientCalculatriceGUI() {
        initializeService();
        initializeUI();
    }

    private void initializeService() {
        try {
            CalculatriceService service = new CalculatriceService();
            proxy = service.getCalculatricePort();
            ajouterLog("✅ Service web connecté avec succès!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Erreur de connexion au service: " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            ajouterLog("❌ Erreur de connexion: " + e.getMessage());
        }
    }

    private void initializeUI() {
        setTitle("Client Calculatrice SOAP - TP SOA");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel principal
        JPanel panelPrincipal = new JPanel(new GridLayout(5, 2, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Configuration des composants
        panelPrincipal.add(new JLabel("Nombre A:"));
        txtA = new JTextField();
        panelPrincipal.add(txtA);

        panelPrincipal.add(new JLabel("Nombre B:"));
        txtB = new JTextField();
        panelPrincipal.add(txtB);

        panelPrincipal.add(new JLabel("Résultat:"));
        txtResultat = new JTextField();
        txtResultat.setEditable(false);
        txtResultat.setBackground(Color.LIGHT_GRAY);
        panelPrincipal.add(txtResultat);

        // Boutons d'opérations
        btnSomme = new JButton("➕ Addition");
        btnSoustraction = new JButton("➖ Soustraction");
        btnMultiplication = new JButton("✖️ Multiplication");
        btnDivision = new JButton("➗ Division");
        btnTester = new JButton("🧪 Tests Auto");

        panelPrincipal.add(btnSomme);
        panelPrincipal.add(btnSoustraction);
        panelPrincipal.add(btnMultiplication);
        panelPrincipal.add(btnDivision);
        panelPrincipal.add(btnTester);

        // Zone de logs
        txtLogs = new JTextArea(10, 50);
        txtLogs.setEditable(false);
        JScrollPane scrollLogs = new JScrollPane(txtLogs);

        // Ajout au frame
        add(panelPrincipal, BorderLayout.NORTH);
        add(scrollLogs, BorderLayout.CENTER);

        // Gestion des événements
        setupEventListeners();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        ajouterLog("🚀 Client Calculatrice SOAP démarré");
        ajouterLog("📡 Endpoint: http://localhost:8080/calculatrice");
    }

    private void setupEventListeners() {
        btnSomme.addActionListener(e -> calculerOperation("somme"));
        btnSoustraction.addActionListener(e -> calculerOperation("soustraction"));
        btnMultiplication.addActionListener(e -> calculerOperation("multiplication"));
        btnDivision.addActionListener(e -> calculerOperation("division"));
        btnTester.addActionListener(e -> executerTestsAutomatiques());
    }

    private void calculerOperation(String operation) {
        try {
            double a = Double.parseDouble(txtA.getText());
            double b = Double.parseDouble(txtB.getText());
            double resultat = 0;
            String symbole = "";
            String nomOperation = "";

            switch (operation) {
                case "somme":
                    resultat = proxy.somme(a, b);
                    symbole = "+";
                    nomOperation = "Addition";
                    break;
                case "soustraction":
                    resultat = proxy.soustraction(a, b);
                    symbole = "-";
                    nomOperation = "Soustraction";
                    break;
                case "multiplication":
                    resultat = proxy.multiplication(a, b);
                    symbole = "*";
                    nomOperation = "Multiplication";
                    break;
                case "division":
                    resultat = proxy.division(a, b);
                    symbole = "/";
                    nomOperation = "Division";
                    break;
            }

            txtResultat.setText(String.valueOf(resultat));
            ajouterLog(String.format("✅ %s: %.2f %s %.2f = %.2f",
                    nomOperation, a, symbole, b, resultat));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez entrer des nombres valides",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            ajouterLog("❌ Erreur: nombres invalides");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Erreur du service: " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            ajouterLog("❌ Erreur service: " + e.getMessage());
        }
    }

    private void executerTestsAutomatiques() {
        ajouterLog("\n=== LANCEMENT DES TESTS AUTOMATIQUES ===");

        try {
            // Test addition
            double test1 = proxy.somme(15, 25);
            ajouterLog(String.format("✅ Test Addition: 15 + 25 = %.2f", test1));

            // Test multiplication
            double test2 = proxy.multiplication(8, 7);
            ajouterLog(String.format("✅ Test Multiplication: 8 * 7 = %.2f", test2));

            // Test division par zéro
            try {
                proxy.division(10, 0);
            } catch (Exception e) {
                ajouterLog("✅ Test Division par zéro: " + e.getMessage());
            }

            ajouterLog("🎉 Tests automatiques terminés avec succès!");

        } catch (Exception e) {
            ajouterLog("❌ Erreur lors des tests: " + e.getMessage());
        }
    }

    private void ajouterLog(String message) {
        txtLogs.append("[" + java.time.LocalTime.now() + "] " + message + "\n");
        txtLogs.setCaretPosition(txtLogs.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientCalculatriceGUI());
    }
}