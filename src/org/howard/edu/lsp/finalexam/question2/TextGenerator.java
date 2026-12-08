package org.howard.edu.lsp.finalexam.question2;

/**
 * Creates Text documents using the Factory Method Pattern.
 */
public class TextGenerator extends DocumentGenerator {

    /**
     * Creates a Text document.
     *
     * @return a new TextDocument instance
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}