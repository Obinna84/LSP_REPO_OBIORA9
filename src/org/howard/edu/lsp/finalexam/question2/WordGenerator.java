package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates Word documents using the Factory Method Pattern.
 */
public class WordGenerator extends DocumentGenerator {

    /**
     * Creates a Word document.
     *
     * @return a new WordDocument instance
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}