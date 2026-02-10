package GUI;

import File.FileLoader;
import pachet.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserGUI extends JFrame {
    private JTable carsTable;
    private DefaultTableModel tableModel;
    private JButton viewCarsButton;
    private JButton calculatePriceButton;
    private JButton rentCarButton;
    private JButton logoutButton;

    public UserGUI() {
        setTitle("SpeedRent - Meniu User");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadAvailableCars();

        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("MENIU USER");
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        String[] columnNames = {"ID", "Model", "Pret", "An", "Motorizare", "Disponibilitate"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        carsTable = new JTable(tableModel);
        carsTable.setRowHeight(25);
        carsTable.getTableHeader().setBackground(new Color(0, 153, 204));
        carsTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(carsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(new Color(240, 240, 240));

        viewCarsButton = createButton("Refresh Masini", new Color(0, 153, 76));
        calculatePriceButton = createButton("Calculeaza Pret", new Color(0, 102, 204));
        rentCarButton = createButton("Inchiriaza Masina", new Color(255, 153, 0));
        logoutButton = createButton("Logout", new Color(204, 0, 0));

        buttonPanel.add(viewCarsButton);
        buttonPanel.add(calculatePriceButton);
        buttonPanel.add(rentCarButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);

        viewCarsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadAvailableCars();
            }
        });

        calculatePriceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculatePrice();
            }
        });

        rentCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rentCar();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FileLoader.saveCarsToFile();
                FileLoader.savePeopleToFile();
                dispose();
                new LoginGUI();
            }
        });
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(180, 40));
        return button;
    }

    private void loadAvailableCars() {

        tableModel.setRowCount(0);
        int availableCount = 0;

        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            System.out.println("  Verificare mașină " + (i+1) + ": " + car.name + " - Disponibilă: " + car.available);

            if (car.available) {
                Object[] row = {
                        car.getId(),
                        car.name,
                        car.price,
                        car.year,
                        car.engine + "L",
                        "Da"
                };
                tableModel.addRow(row);
                availableCount++;
                System.out.println("Adaugata in tabel");
            } else {
                System.out.println("Nu este disponibila!");
            }
        }

    }

    private void calculatePrice() {
        String idStr = JOptionPane.showInputDialog(this, "Car ID:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int carId = Integer.parseInt(idStr);
            String daysStr = JOptionPane.showInputDialog(this, "Nr. de zile:");
            if (daysStr == null || daysStr.trim().isEmpty()) return;

            int days = Integer.parseInt(daysStr);

            Cars car = findCarById(carId);
            if (car != null && car.available) {
                String priceStr = car.price.replaceAll("[^0-9]", "");
                int dailyPrice = Integer.parseInt(priceStr);
                int totalPrice = dailyPrice * days;

                String message = String.format(
                        "Masina: %s\nPret/zi: $%d\nZile: %d\n\nPRET TOTAL: $%d",
                        car.name, dailyPrice, days, totalPrice
                );

                JOptionPane.showMessageDialog(this, message, "Calculare pret", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Masina nu este valabila!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Optiune invalida!", "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void rentCar() {
        String idStr = JOptionPane.showInputDialog(this, "Car ID de inchiriat:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int carId = Integer.parseInt(idStr);
            Cars car = findCarById(carId);

            if (car != null && car.available) {
                JTextField nameField = new JTextField();
                JTextField lastNameField = new JTextField();
                JTextField phoneField = new JTextField();
                JTextField emailField = new JTextField();

                Object[] message = {
                        "Nume:", nameField,
                        "Nume de familie:", lastNameField,
                        "Nr. telefon:", phoneField,
                        "Email:", emailField
                };

                int option = JOptionPane.showConfirmDialog(this, message, "Informatii inchiriere", JOptionPane.OK_CANCEL_OPTION);

                if (option == JOptionPane.OK_OPTION) {
                    String name = nameField.getText();
                    String lastName = lastNameField.getText();
                    String phone = phoneField.getText();
                    String email = emailField.getText();

                    if (!name.isEmpty() && !lastName.isEmpty() && !phone.isEmpty() && !email.isEmpty()) {
                        car.available = false;
                        People person = new People(name, lastName, carId, phone, email);
                        People.allPeople.add(person);

                        FileLoader.saveCarsToFile();
                        FileLoader.savePeopleToFile();

                        JOptionPane.showMessageDialog(this,
                                "Masina inchiriata cu succes!\nBucurate de " + car.name + "!",
                                "Succes",
                                JOptionPane.INFORMATION_MESSAGE);

                        loadAvailableCars();
                    } else {
                        JOptionPane.showMessageDialog(this, "Toate campurile sunt obligatorii!", "Eroare", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Masina nu este disponibila!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Car ID invalid!", "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Cars findCarById(int id) {
        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            if (car.getId() == id) {
                return car;
            }
        }
        return null;
    }
}