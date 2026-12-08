package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests document generation, shared registry identity,
 * and application-wide document counting.
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test void testPDFGeneration() {
        DocumentGenerator generator = new PDFGenerator();
        String result = generator.generate();

        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test void testWordGeneration() {
        DocumentGenerator generator = new WordGenerator();
        String result = generator.generate();

        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test void testTextGeneration() {
        DocumentGenerator generator = new TextGenerator();
        String result = generator.generate();

        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();

        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test void testApplicationWideDocumentCount() {
        DocumentGenerator pdfGenerator = new PDFGenerator();
        DocumentGenerator wordGenerator = new WordGenerator();
        DocumentGenerator textGenerator = new TextGenerator();

        int initialCount = pdfGenerator.getDocumentCount();

        pdfGenerator.generate();
        wordGenerator.generate();
        textGenerator.generate();

        int finalCount = pdfGenerator.getDocumentCount();

        assertEquals(3, finalCount - initialCount);

        assertEquals(finalCount, wordGenerator.getDocumentCount());
        assertEquals(finalCount, textGenerator.getDocumentCount());
        assertEquals(finalCount,
                DocumentRegistry.getInstance().getDocumentCount());
    }
}