package com.saperp.reports;

import com.saperp.modules.mm.Inventory;
import com.saperp.modules.mm.MMService;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.IOException;
import java.util.List;

public class MMReportGenerator extends ReportGenerator {

    private MMService mmService;

    public MMReportGenerator() {
        super("INVENTORY REPORT");
        this.mmService = new MMService();
    }

    public void generateInventoryReport() throws IOException {
        List<Inventory> inventory = mmService.getAllInventory();

        PDPage page = addNewPage();
        PDPageContentStream contentStream = new PDPageContentStream(document, page);

        float yPosition = PDRectangle.A4.getHeight() - MARGIN;

        // Header
        addHeader(contentStream, yPosition);
        yPosition -= LINE_HEIGHT * 3 + 20;

        // Draw separator line
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT;

        // Table headers
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("Code");
        contentStream.newLineAtOffset(70, 0);
        contentStream.showText("Material Name");
        contentStream.newLineAtOffset(180, 0);
        contentStream.showText("Warehouse");
        contentStream.newLineAtOffset(120, 0);
        contentStream.showText("Quantity");
        contentStream.endText();

        yPosition -= LINE_HEIGHT;
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT;

        // Inventory data
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        int totalQuantity = 0;

        for (Inventory inv : inventory) {
            // Check if we need a new page
            if (yPosition < MARGIN + 50) {
                addFooter(contentStream, 1, 1);
                contentStream.close();
                page = addNewPage();
                contentStream = new PDPageContentStream(document, page);
                yPosition = PDRectangle.A4.getHeight() - MARGIN;
            }

            contentStream.beginText();
            contentStream.newLineAtOffset(MARGIN, yPosition);
            contentStream.showText(inv.getMaterialCode());
            contentStream.newLineAtOffset(70, 0);
            contentStream.showText(inv.getMaterialName());
            contentStream.newLineAtOffset(180, 0);
            contentStream.showText(inv.getWarehouse());
            contentStream.newLineAtOffset(120, 0);
            contentStream.showText(String.valueOf(inv.getQuantity()));
            contentStream.endText();

            totalQuantity += inv.getQuantity();
            yPosition -= LINE_HEIGHT;
        }

        yPosition -= LINE_HEIGHT;
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT * 2;

        // Summary
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("Total Items: " + inventory.size());
        contentStream.newLineAtOffset(200, 0);
        contentStream.showText("Total Quantity: " + totalQuantity);
        contentStream.endText();

        // Footer
        addFooter(contentStream, 1, 1);
        contentStream.close();

        savePDF();
    }

    @Override
    protected String getReportType() {
        return "mm_inventory";
    }
}
