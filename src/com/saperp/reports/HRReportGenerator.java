package com.saperp.reports;

import com.saperp.modules.hr.Employee;
import com.saperp.modules.hr.HRService;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.IOException;
import java.util.List;

public class HRReportGenerator extends ReportGenerator {

    private HRService hrService;

    public HRReportGenerator() {
        super("EMPLOYEE LIST REPORT");
        this.hrService = new HRService();
    }

    public void generateEmployeeListReport() throws IOException {
        List<Employee> employees = hrService.getAllEmployees();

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
        contentStream.showText("ID");
        contentStream.newLineAtOffset(30, 0);
        contentStream.showText("Name");
        contentStream.newLineAtOffset(130, 0);
        contentStream.showText("Department");
        contentStream.newLineAtOffset(100, 0);
        contentStream.showText("Position");
        contentStream.newLineAtOffset(100, 0);
        contentStream.showText("Salary");
        contentStream.endText();

        yPosition -= LINE_HEIGHT;
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT;

        // Employee data
        contentStream.setFont(PDType1Font.HELVETICA, FONT_SIZE_NORMAL);

        for (Employee emp : employees) {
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
            contentStream.showText(String.valueOf(emp.getId()));
            contentStream.newLineAtOffset(30, 0);
            contentStream.showText(emp.getFullName());
            contentStream.newLineAtOffset(130, 0);
            contentStream.showText(emp.getDepartment());
            contentStream.newLineAtOffset(100, 0);
            contentStream.showText(emp.getPosition());
            contentStream.newLineAtOffset(100, 0);
            contentStream.showText(String.format("%.2f", emp.getSalary()));
            contentStream.endText();

            yPosition -= LINE_HEIGHT;
        }

        yPosition -= LINE_HEIGHT;
        drawLine(contentStream, yPosition);
        yPosition -= LINE_HEIGHT * 2;

        // Summary
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, FONT_SIZE_NORMAL);
        contentStream.beginText();
        contentStream.newLineAtOffset(MARGIN, yPosition);
        contentStream.showText("Total Employees: " + employees.size());
        contentStream.endText();

        // Footer
        addFooter(contentStream, 1, 1);
        contentStream.close();

        savePDF();
    }

    @Override
    protected String getReportType() {
        return "hr_employees";
    }
}
