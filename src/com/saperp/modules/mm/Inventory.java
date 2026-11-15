package com.saperp.modules.mm;

public class Inventory {
    private int id;
    private int materialId;
    private String materialCode;
    private String materialName;
    private String warehouse;
    private int quantity;

    public Inventory() {
    }

    public Inventory(int id, int materialId, String warehouse, int quantity) {
        this.id = id;
        this.materialId = materialId;
        this.warehouse = warehouse;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMaterialId() {
        return materialId;
    }

    public void setMaterialId(int materialId) {
        this.materialId = materialId;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return warehouse + ": " + materialName + " (Qty: " + quantity + ")";
    }
}
