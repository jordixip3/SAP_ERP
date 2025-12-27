package com.saperp.ui.panels;

import com.saperp.modules.mm.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MMPanel extends JPanel {

    private MMService mmService;
    private JTabbedPane tabbedPane;

    // Materials tab
    private JTable materialsTable;
    private DefaultTableModel materialsModel;
    private JTextField matCodeField, matNameField, descField, categoryField, uomField, priceField, reorderField;

    // Inventory tab
    private JTable inventoryTable;
    private DefaultTableModel inventoryModel;
    private JComboBox<Material> materialCombo;
    private JTextField warehouseField, quantityField;

    public MMPanel() {
        this.mmService = new MMService();

        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Materials Catalog", createMaterialsPanel());
        tabbedPane.addTab("Inventory", createInventoryPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createMaterialsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] columns = { "ID", "Code", "Name", "Category", "UoM", "Price", "Reorder Level" };
        materialsModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        materialsTable = new JTable(materialsModel);
        JScrollPane scrollPane = new JScrollPane(materialsTable);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("New Material"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Material Code:"), gbc);
        gbc.gridx = 1;
        matCodeField = new JTextField(15);
        formPanel.add(matCodeField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Material Name:"), gbc);
        gbc.gridx = 1;
        matNameField = new JTextField(15);
        formPanel.add(matNameField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        descField = new JTextField(15);
        formPanel.add(descField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryField = new JTextField(15);
        formPanel.add(categoryField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Unit of Measure:"), gbc);
        gbc.gridx = 1;
        uomField = new JTextField(15);
        formPanel.add(uomField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Unit Price:"), gbc);
        gbc.gridx = 1;
        priceField = new JTextField(15);
        formPanel.add(priceField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(new JLabel("Reorder Level:"), gbc);
        gbc.gridx = 1;
        reorderField = new JTextField(15);
        formPanel.add(reorderField, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        JButton addMatBtn = new JButton("Add Material");
        addMatBtn.addActionListener(e -> addMaterial());
        formPanel.add(addMatBtn, gbc);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.EAST);

        loadMaterials();
        return panel;
    }

    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] columns = { "ID", "Material Code", "Material Name", "Warehouse", "Quantity" };
        inventoryModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        inventoryTable = new JTable(inventoryModel);
        JScrollPane scrollPane = new JScrollPane(inventoryTable);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Update Inventory"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Material:"), gbc);
        gbc.gridx = 1;
        materialCombo = new JComboBox<>();
        formPanel.add(materialCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Warehouse:"), gbc);
        gbc.gridx = 1;
        warehouseField = new JTextField("Main Warehouse", 15);
        formPanel.add(warehouseField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Quantity Change:"), gbc);
        gbc.gridx = 1;
        quantityField = new JTextField(15);
        formPanel.add(quantityField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JButton updateInvBtn = new JButton("Update Inventory");
        updateInvBtn.addActionListener(e -> updateInventory());
        formPanel.add(updateInvBtn, gbc);

        gbc.gridy = 4;
        JLabel helpLabel = new JLabel(
                "<html><i>Use positive numbers for goods receipt,<br>negative for goods issue</i></html>");
        helpLabel.setForeground(Color.GRAY);
        formPanel.add(helpLabel, gbc);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.EAST);

        loadMaterialsCombo();
        loadInventory();
        return panel;
    }

    private void loadMaterials() {
        materialsModel.setRowCount(0);
        for (Material mat : mmService.getAllMaterials()) {
            materialsModel.addRow(new Object[] {
                    mat.getId(),
                    mat.getMaterialCode(),
                    mat.getMaterialName(),
                    mat.getCategory(),
                    mat.getUnitOfMeasure(),
                    String.format("%.2f", mat.getUnitPrice()),
                    mat.getReorderLevel()
            });
        }
    }

    private void loadMaterialsCombo() {
        materialCombo.removeAllItems();
        for (Material mat : mmService.getAllMaterials()) {
            materialCombo.addItem(mat);
        }
    }

    private void loadInventory() {
        inventoryModel.setRowCount(0);
        for (Inventory inv : mmService.getAllInventory()) {
            inventoryModel.addRow(new Object[] {
                    inv.getId(),
                    inv.getMaterialCode(),
                    inv.getMaterialName(),
                    inv.getWarehouse(),
                    inv.getQuantity()
            });
        }
    }

    private void addMaterial() {
        try {
            Material mat = new Material();
            mat.setMaterialCode(matCodeField.getText().trim());
            mat.setMaterialName(matNameField.getText().trim());
            mat.setDescription(descField.getText().trim());
            mat.setCategory(categoryField.getText().trim());
            mat.setUnitOfMeasure(uomField.getText().trim());
            mat.setUnitPrice(Double.parseDouble(priceField.getText().trim()));
            mat.setReorderLevel(Integer.parseInt(reorderField.getText().trim()));

            if (mmService.addMaterial(mat)) {
                JOptionPane.showMessageDialog(this, "Material added successfully!");
                loadMaterials();
                loadMaterialsCombo();
                matCodeField.setText("");
                matNameField.setText("");
                descField.setText("");
                categoryField.setText("");
                uomField.setText("");
                priceField.setText("");
                reorderField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add material", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateInventory() {
        try {
            Material selectedMaterial = (Material) materialCombo.getSelectedItem();
            if (selectedMaterial == null) {
                JOptionPane.showMessageDialog(this, "Please select a material", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int quantityChange = Integer.parseInt(quantityField.getText().trim());
            String warehouse = warehouseField.getText().trim();

            if (mmService.updateInventory(selectedMaterial.getId(), warehouse, quantityChange)) {
                JOptionPane.showMessageDialog(this, "Inventory updated successfully!");
                loadInventory();
                quantityField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update inventory", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
