package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines the common document generation workflow and delegates
 * document creation to concrete generator subclasses.
 */
public abstract class DocumentGenerator {

    private final DocumentRegistry registry =
            DocumentRegistry.getInstance();

    /**
     * Creates a document of the appropriate type.
     * Concrete subclasses determine which document to instantiate.
     *
     * @return the created document
     */
    protected abstract Document createDocument();

    /**
     * Generates a document and records its successful generation
     * in the shared document registry.
     *
     * @return the document generation message
     */
    public final String generate() {
        Document document = createDocument();
        String result = document.generate();

        registry.recordDocument();

        return result;
    }

    /**
     * Returns the application-wide count of generated documents.
     *
     * @return the shared document count
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}