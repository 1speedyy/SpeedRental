package GUI;

import File.FileLoader;
import pachet.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class AdminGUI extends JFrame {
    private JTable carsTable;
    private DefaultTableModel tableModel;
    private JButton viewCarsButton;
    private JButton addCarButton;
    private JButton deleteCarButton;
    private JButton changePriceButton;
    private JButton changeAvailabilityButton;
    private JButton viewPeopleButton;
    private JButton logoutButton;

    public AdminGUI() {
        setTitle("SpeedRent - Meniu Admin");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadAllCars();

        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(255, 0, 0));
        JLabel titleLabel = new JLabel("MENIU ADMIN");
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
        carsTable.getTableHeader().setBackground(new Color(255, 0, 0));
        carsTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(carsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 4, 10, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        viewCarsButton = createButton("Refresh", new Color(0, 153, 76));
        addCarButton = createButton("Adauga Masini", new Color(0, 153, 76));
        deleteCarButton = createButton("Sterge Masini", new Color(204, 0, 0));
        changePriceButton = createButton("Schimba Pret", new Color(0, 102, 204));
        changeAvailabilityButton = createButton("Schimba disponibilitatea", new Color(255, 153, 0));
        viewPeopleButton = createButton("Persoane", new Color(102, 51, 153));
        logoutButton = createButton("Logout", new Color(100, 100, 100));

        buttonPanel.add(viewCarsButton);
        buttonPanel.add(addCarButton);
        buttonPanel.add(deleteCarButton);
        buttonPanel.add(changePriceButton);
        buttonPanel.add(changeAvailabilityButton);
        buttonPanel.add(viewPeopleButton);
        buttonPanel.add(new JLabel()); // spacer
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);

        viewCarsButton.addActionListener(e -> loadAllCars());
        addCarButton.addActionListener(e -> addCar());
        deleteCarButton.addActionListener(e -> deleteCar());
        changePriceButton.addActionListener(e -> changePrice());
        changeAvailabilityButton.addActionListener(e -> changeAvailability());
        viewPeopleButton.addActionListener(e -> viewPeople());
        logoutButton.addActionListener(e -> {

            FileLoader.saveCarsToFile();
            FileLoader.savePeopleToFile();
            dispose();
            new LoginGUI();
        });
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        return button;
    }

    private void loadAllCars() {
        tableModel.setRowCount(0);
        for (int i = 0; i < Cars.allCars.size(); i++) {
            Cars car = (Cars) Cars.allCars.get(i);
            Object[] row = {
                    car.getId(),
                    car.name,
                    car.price,
                    car.year,
                    car.engine + "L",
                    car.available ? "Da" : "Nu"
            };
            tableModel.addRow(row);
        }
    }

    private void addCar() {
        JTextField brandField = new JTextField();
        JTextField yearField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField engineField = new JTextField();

        Object[] message = {
                "Brand:", brandField,
                "An:", yearField,
                "Pret ", priceField,
                "Motorizare:", engineField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Adauga masina noua", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            try {
                String brand = brandField.getText();
                int year = Integer.parseInt(yearField.getText());
                String price = priceField.getText();
                double engine = Double.parseDouble(engineField.getText());

                int newId = 1;
                for (int i = 0; i < Cars.allCars.size(); i++) {
                    Cars c = (Cars) Cars.allCars.get(i);
                    if (c.getId() >= newId) {
                        newId = c.getId() + 1;
                    }
                }

                Cars newCar = new Cars(brand, price, newId, year, engine);
                Cars.allCars.add(newCar);


                FileLoader.saveCarsToFile();

                JOptionPane.showMessageDialog(this, "Masina adaugata cu succes!", "Succes", JOptionPane.INFORMATION_MESSAGE);
                loadAllCars();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Formatul nu este valid!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteCar() {
        String idStr = JOptionPane.showInputDialog(this, "Car ID de sters:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int carId = Integer.parseInt(idStr);

            for (int i = 0; i < Cars.allCars.size(); i++) {
                Cars car = (Cars) Cars.allCars.get(i);
                if (car.getId() == carId) {
                    int confirm = JOptionPane.showConfirmDialog(this,
                            "Sigur vrei sa stergi masina " + car.name + "?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        Cars.allCars.remove(i);
                        FileLoader.saveCarsToFile();
                        JOptionPane.showMessageDialog(this, "Masina stearsa cu succes!", "Succes", JOptionPane.INFORMATION_MESSAGE);
                        loadAllCars();
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Masina nu a fost gasita!", "Eroare", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Car ID invalid!", "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void changePrice() {
        String idStr = JOptionPane.showInputDialog(this, "Car ID:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int carId = Integer.parseInt(idStr);
            Cars car = findCarById(carId);

            if (car != null) {
                String newPrice = JOptionPane.showInputDialog(this, "Pretul curent: " + car.price + "\nNoul pret:");
                if (newPrice != null && !newPrice.trim().isEmpty()) {
                    car.price = newPrice;
                    FileLoader.saveCarsToFile();
                    JOptionPane.showMessageDialog(this, "Pret salvat cu succes", "Succes", JOptionPane.INFORMATION_MESSAGE);
                    loadAllCars();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Masina nu a fost gasita!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Car ID invalid!", "Eroare!", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void changeAvailability() {
        String idStr = JOptionPane.showInputDialog(this, "Car ID:");
        if (idStr == null || idStr.trim().isEmpty()) return;

        try {
            int carId = Integer.parseInt(idStr);
            Cars car = findCarById(carId);

            if (car != null) {
                car.available = !car.available;
                FileLoader.saveCarsToFile();
                String status = car.available ? "VALABILA" : "INDISPONIBILA";
                JOptionPane.showMessageDialog(this,
                        "Masina este acum: " + status,
                        "Succes",
                        JOptionPane.INFORMATION_MESSAGE);
                loadAllCars();
            } else {
                JOptionPane.showMessageDialog(this, "Masina nu a fost gasita!", "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Car ID invalid!", "Eroare", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewPeople() {
        StringBuilder sb = new StringBuilder();
        sb.append("Toti clientii: \n\n");

        for (int i = 0; i < People.allPeople.size(); i++) {
            People person = (People) People.allPeople.get(i);
            sb.append("Persoana #").append(i + 1).append("\n");
            sb.append(person.toString()).append("\n");
            sb.append("─────────────────────────\n");
        }

        if (People.allPeople.isEmpty()) {
            sb.append("Nu exista clienti inca!");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);


        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(this, scrollPane, "Clienti inregistrati", JOptionPane.INFORMATION_MESSAGE);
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