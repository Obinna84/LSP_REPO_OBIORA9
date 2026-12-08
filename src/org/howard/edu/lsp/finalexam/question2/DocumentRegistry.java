package org.howard.edu.lsp.finalexam.question2;

/**
 * Maintains a shared application-wide count of generated documents.
 * Implements the Singleton Pattern to ensure that all document
 * generators use the same registry instance.
 */
public final class DocumentRegistry {

    private static final DocumentRegistry INSTANCE =
            new DocumentRegistry();

    private int documentCount = 0;

    /**
     * Prevents external creation of registry instances.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the shared registry instance.
     *
     * @return the singleton DocumentRegistry instance
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Increments the count of successfully generated documents.
     */
    public void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return the total number of generated documents
     */
    public int getDocumentCount() {
        return documentCount;
    }
}