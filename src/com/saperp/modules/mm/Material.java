package com.saperp.modules.mm;

public class Material {
    private int id;
    private String materialCode;
    private String materialName;
    private String description;
    private String category;
    private String unitOfMeasure;
    private double unitPrice;
    private int reorderLevel;

    public Material() {
    }

    public Material(int id, String materialCode, String materialName, String description,
            String category, String unitOfMeasure, double unitPrice, int reorderLevel) {
        this.id = id;
        this.materialCode = materialCode;
        this.materialName = materialName;
        this.description = description;
        this.category = category;
        this.unitOfMeasure = unitOfMeasure;
        this.unitPrice = unitPrice;
        this.reorderLevel = reorderLevel;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    @Override
    public String toString() {
        return materialCode + " - " + materialName;
    }
}
