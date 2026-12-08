package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates PDF documents using the Factory Method Pattern.
 */
public class PDFGenerator extends DocumentGenerator {

    /**
     * Creates a PDF document.
     *
     * @return a new PDFDocument instance
     */
    @Override
    protected Document createDocument() {
        return new PDFDocument();
    }
}