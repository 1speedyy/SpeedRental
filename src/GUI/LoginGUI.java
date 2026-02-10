package GUI;


import File.FileLoader;
import pachet.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginGUI extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton cancelButton;
    private JPanel mainPanel;

    public LoginGUI() {
        setTitle("SpeedRental - Login");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(10,10));
        mainPanel.setBackground(new Color(240, 240, 240));

        JLabel titleLabel = new JLabel("SPEEDRENTAL");
        titleLabel.setForeground(new Color(0, 102, 204));
        mainPanel.add(titleLabel, BorderLayout.CENTER);

        JLabel userLabel = new JLabel("Nume:");
        mainPanel.add(userLabel);

        usernameField = new JTextField(15);
        mainPanel.add(usernameField);

        JLabel passLabel = new JLabel("Parola:");
        mainPanel.add(passLabel);

        passwordField = new JPasswordField(15);
        mainPanel.add(passwordField);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 153, 76));
        loginButton.setForeground(Color.WHITE);

        cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(204, 0, 0));
        cancelButton.setForeground(Color.WHITE);


        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);
        mainPanel.add(buttonPanel);

        add(mainPanel);


        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FileLoader.loadCarsFromFile();
                FileLoader.savePeopleToFile();
                System.out.println("Date salvate");
                System.exit(0);
            }
        });
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        User user = AuthSystem.login(username, password);

        if (user != null) {
            JOptionPane.showMessageDialog(this,
                    "Bun Venit, " + user.getUsername() + "!\nRol: " + user.getRole(),
                    "Logare cu succes!",
                    JOptionPane.INFORMATION_MESSAGE);

            dispose();

            if (user.isAdmin()) {
                new AdminGUI();
            } else {
                new UserGUI();
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Nume sau parola gresite!",
                    "Logare esuata",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FileLoader.loadCarsFromFile();
                FileLoader.loadPeopleFromFile();

                System.out.println("Salvat " + Cars.allCars.size() + " masini");
                System.out.println("Salvat " + People.allPeople.size() + " persoane");

                new LoginGUI();
            }
        });
    }
}