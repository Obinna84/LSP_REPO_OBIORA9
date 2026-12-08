package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines the common behavior for supported document types.
 */
public interface Document {

    /**
     * Generates a document of the implemented type.
     *
     * @return the document generation message
     */
    String generate();
}