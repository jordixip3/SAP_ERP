package com.saperp.reports;

import com.saperp.modules.fi.FIService;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.IOException;

public class FIReportGenerator extends ReportGenerator {

    private FIService fiService;

    public FIReportGenerator() {
        super("BALANCE SHEET REPORT");
        this.fiService = new FIService();
    }

    public void generateBalanceSheetReport() throws IOException {
        PDPage page = addNewPage();
        PDPageContentStream contentStream = new PDPageContentStream(document, page);

        float yPosition = PDRectangle.A4.getHeight() - MARGIN;

        // Header
        addHeader(contentStream, yPosition);
        yPosition -= LINE_HEIGHT * 3 + 30;

        // ASSETS
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("ASSETS");
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        double totalAssets = fiService.getTotalBalance("ASSET");
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN + 20, yPosition);
        contentStream.showText("Total Assets");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", totalAssets));
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        // LIABILITIES
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("LIABILITIES");
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        double totalLiabilities = fiService.getTotalBalance("LIABILITY");
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN + 20, yPosition);
        contentStream.showText("Total Liabilities");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", totalLiabilities));
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        // EQUITY
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("EQUITY");
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        double totalEquity = fiService.getTotalBalance("EQUITY");
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN + 20, yPosition);
        contentStream.showText("Total Equity");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", totalEquity));
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        // REVENUE
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("REVENUE");
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        double totalRevenue = fiService.getTotalBalance("REVENUE");
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN + 20, yPosition);
        contentStream.showText("Total Revenue");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", totalRevenue));
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        // EXPENSES
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("EXPENSES");
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 2;

        double totalExpenses = fiService.getTotalBalance("EXPENSE");
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN + 20, yPosition);
        contentStream.showText("Total Expenses");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", totalExpenses));
        contentStream.endText();
        yPosition -= LINE_HEIGHT * 3;

        // Summary line
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT * 2;

        double netIncome = totalRevenue - totalExpenses;
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_HEADER);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("NET INCOME");
        contentStream.newLineAtOffset(300, 0);
        contentStream.showText(String.format("%.2f EUR", netIncome));
        contentStream.endText();

        // Footer
        addFooter(contentStream, 1, 1);
        contentStream.close();

        savePDF();
    }

    @Override
    protected String getReportType() {
        return "fi_balance";
    }
}
