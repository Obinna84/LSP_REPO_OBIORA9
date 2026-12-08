package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a PDF document.
 */
public class PDFDocument implements Document {

    /**
     * Generates a PDF document.
     *
     * @return the PDF document generation message
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}