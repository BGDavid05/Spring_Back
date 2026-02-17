package edu.bbte.idde.bdim2323.ui;

import edu.bbte.idde.bdim2323.model.UsedCar;
import edu.bbte.idde.bdim2323.exception.CarNotFoundException;
import edu.bbte.idde.bdim2323.exception.DataAccessException;
import edu.bbte.idde.bdim2323.service.UsedCarService;
import edu.bbte.idde.bdim2323.service.UsedCarServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class UsedCarApp extends JFrame {

    private final UsedCarService service;
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField titleField;
    private final JTextField brandField;
    private final JTextField yearField;
    private final JTextField priceField;
    private final JTextField kilometersField;

    public UsedCarApp() {
        super();
        this.service = new UsedCarServiceImpl();

        setTitle("Used Car Management System");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Title", "Brand", "Year", "Price", "Kilometers", "Upload Date"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(6, 1));
        formPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        formPanel.add(titleField);

        formPanel.add(new JLabel("Brand:"));
        brandField = new JTextField();
        formPanel.add(brandField);

        formPanel.add(new JLabel("Year:"));
        yearField = new JTextField();
        formPanel.add(yearField);

        formPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("Kilometers:"));
        kilometersField = new JTextField();
        formPanel.add(kilometersField);

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> addCar());
        buttonPanel.add(addButton);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> updateCar());
        buttonPanel.add(updateButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteCar());
        buttonPanel.add(deleteButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        buttonPanel.add(refreshButton);

        formPanel.add(buttonPanel);

        add(formPanel, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                loadCarToForm();
            }
        });

        refreshTable();
    }

    private void addCar() {
        try {
            UsedCar car = new UsedCar();
            car.setTitle(titleField.getText());
            car.setBrand(brandField.getText());
            car.setYear(Integer.parseInt(yearField.getText()));
            car.setPrice(Double.parseDouble(priceField.getText()));
            car.setKilometers(Integer.parseInt(kilometersField.getText()));
            car.setUploadDate(LocalDate.now());

            service.addCar(car);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Car added successfully!");
        } catch (DataAccessException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCar() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car to update");
            return;
        }

        try {
            Long id = (Long) tableModel.getValueAt(selectedRow, 0);
            UsedCar car = service.getCarById(id);

            car.setTitle(titleField.getText());
            car.setBrand(brandField.getText());
            car.setYear(Integer.parseInt(yearField.getText()));
            car.setPrice(Double.parseDouble(priceField.getText()));
            car.setKilometers(Integer.parseInt(kilometersField.getText()));

            service.updateCar(car);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Car updated successfully!");
        } catch (DataAccessException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (CarNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Car not found!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCar() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a car to delete");
            return;
        }

        try {
            Long id = (Long) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this car?");

            if (confirm == JOptionPane.YES_OPTION) {
                service.deleteCar(id);
                refreshTable();
                clearForm();
                JOptionPane.showMessageDialog(this, "Car deleted successfully!");
            }
        } catch (DataAccessException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (CarNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "Car not found!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);
            for (UsedCar car : service.getAllCars()) {
                Object[] row = {
                        car.getId(),
                        car.getTitle(),
                        car.getBrand(),
                        car.getYear(),
                        car.getPrice(),
                        car.getKilometers(),
                        car.getUploadDate()
                };
                tableModel.addRow(row);
            }
        } catch (DataAccessException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCarToForm() {
        int selectedRow = table.getSelectedRow();
        titleField.setText((String) tableModel.getValueAt(selectedRow, 1));
        brandField.setText((String) tableModel.getValueAt(selectedRow, 2));
        yearField.setText(String.valueOf(tableModel.getValueAt(selectedRow, 3)));
        priceField.setText(String.valueOf(tableModel.getValueAt(selectedRow, 4)));
        kilometersField.setText(String.valueOf(tableModel.getValueAt(selectedRow, 5)));
    }

    private void clearForm() {
        titleField.setText("");
        brandField.setText("");
        yearField.setText("");
        priceField.setText("");
        kilometersField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UsedCarApp app = new UsedCarApp();
            app.setVisible(true);
        });
    }
}
