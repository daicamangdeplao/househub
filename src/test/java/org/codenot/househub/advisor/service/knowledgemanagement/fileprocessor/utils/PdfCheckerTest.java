package org.codenot.househub.advisor.service.knowledgemanagement.fileprocessor.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PdfCheckerTest {

    @TempDir
    Path tempDir;

    @Test
    void isPdf_should_return_true() throws IOException {
        Path pdf = Files.writeString(tempDir.resolve("test-doc.pdf"), "%PDF-1.7\n...");
        assertTrue(PdfChecker.isPdf(pdf));
    }

    @Test
    void isPdf_should_return_false() throws IOException {
        Path nonPdf = Files.writeString(tempDir.resolve("test-doc.pdf"), "This is not a PDF file.");
        assertFalse(PdfChecker.isPdf(nonPdf));
    }
}
