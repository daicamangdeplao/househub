package org.codenot.househub.advisor.service.knowledgemanagement;

import org.codenot.househub.advisor.service.knowledgemanagement.fileprocessor.FileProcessorConstant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ImporterTest {

    @Mock
    private FileMover fileMover;

    @Mock
    private Persister persister;

    @InjectMocks
    private Importer sut;

    @Test
    void run_should_be_in_correct_order() {

        sut.run();

        InOrder inOrder = Mockito.inOrder(fileMover, persister);
        inOrder.verify(fileMover).moveDocsToTarget();
        inOrder.verify(persister).process();
        inOrder.verify(fileMover).archiveProcessedFiles(FileProcessorConstant.TXT_FILE_EXTENSION);
        inOrder.verify(fileMover).archiveProcessedFiles(FileProcessorConstant.PDF_FILE_EXTENSION);
    }
}
