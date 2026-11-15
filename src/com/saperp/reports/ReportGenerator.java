package com.saperp.reports;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class ReportGenerator {

    protected PDDocument document;
    protected String reportTitle;
    protected String filename;

    protected static final float MARGIN = 50;
    protected static final float FONT_SIZE_TITLE = 18;
    protected static final float FONT_SIZE_HEADER = 12;
    protected static final float FONT_SIZE_NORMAL = 10;
    protected static final float LINE_HEIGHT = 15;

    public ReportGenerator(String reportTitle) {
        this.reportTitle = reportTitle;
        this.document = new PDDocument();
    }

    protected PDPage addNewPage() {
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        return page;
    }

    protected void addHeader(PDPageContentStream contentStream, float yPosition) throws IOException {
        // Title
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_TITLE);
        centerText(contentStream, "SAP ERP SYSTEM", yPosition);

        yPosition -= LINE_HEIGHT + 5;
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_HEADER);
        centerText(contentStream, reportTitle, yPosition);

        yPosition -= LINE_HEIGHT;
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        centerText(contentStream, "Generated: " + date, yPosition);
    }

    protected void centerText(PDPageContentStream contentStream, String text, float y) throws IOException {
        float titleWidth = PDType1Font.HELVETICA_BOLD.getStringWidth(text) / 1000 * FONT_SIZE_HEADER;
        float titleX = (PDRectangle.A4.getWidth() - titleWidth) / 2;
        contentStream.beginText();
        contentStream.newLineAtOffset(titleX, y);
        contentStream.showText(text);
        contentStream.endText();
    }

    protected void drawLine(PDPageContentStream contentStream, float yPosition) throws IOException {
        contentStream.moveTo(MARGIN, yPosition);
        contentStream.lineTo(PDRectangle.A4.getWidth() - MARGIN, yPosition);
        contentStream.stroke();
    }

    protected void addFooter(PDPageContentStream contentStream, int pageNumber, int totalPages) throws IOException {
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        String pageText = "Page " + pageNumber + " of " + totalPages;
        float textWidth = PDType1Font.HELVETICA.getStringWidth(pageText) / 1000 * FONT_SIZE_NORMAL;
        float textX = (PDRectangle.A4.getWidth() - textWidth) / 2;

        contentStream.beginText();
        contentStream.newLineAtOffset(textX, 30);
        contentStream.showText(pageText);
        contentStream.endText();
    }

    public void savePDF() throws IOException {
        // Create reports directory if it doesn't exist
        File reportsDir = new File("reports");
        if (!reportsDir.exists()) {
            reportsDir.mkdir();
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HHmmss").format(new Date());
        this.filename = "reports/" + getReportType() + "_" + timestamp + ".pdf";

        document.save(filename);
        document.close();

        System.out.println("Report saved: " + filename);
    }

    protected abstract String getReportType();

    public String getFilename() {
        return filename;
    }
}
