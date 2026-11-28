package org.codenot.househub.advisor.service.knowledgemanagement;

import org.codenot.househub.advisor.config.AdvisorConfig;
import org.codenot.househub.advisor.entity.KnowledgeBaseJpaEntity;
import org.codenot.househub.advisor.repository.KnowledgeBaseRepository;
import org.codenot.househub.advisor.service.knowledgemanagement.fileprocessor.parser.DefaultParser;
import org.codenot.househub.advisor.service.knowledgemanagement.fileprocessor.parser.TikaParser;
import org.codenot.househub.advisor.service.knowledgemanagement.uuidmanager.IdGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.embedding.EmbeddingModel;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersisterTest {

    @Mock
    private FileMover.KnowledgeClassifier knowledgeClassifier;
    @Mock
    private IdGenerator idGenerator;
    @Mock
    private KnowledgeBaseRepository repository;
    @Mock
    private EmbeddingModel embeddingService;
    @Mock
    private DefaultParser defaultParser;
    @Mock
    private TikaParser tikaParser;

    private Persister persister;

    @BeforeEach
    void setUp() {
        AdvisorConfig.ServiceProperties properties = new AdvisorConfig.ServiceProperties("src", "target", "archive", "pdf");
        persister = new Persister(knowledgeClassifier, idGenerator, repository, embeddingService, properties, defaultParser, tikaParser);
    }

    @Test
    void persistKnowledge_should_persist_data_correctly() {
        // mock producers
        UUID uuid = UUID.randomUUID();
        float[] embedding = {0.1f, 0.2f, 0.3f};
        when(idGenerator.generateId()).thenReturn(uuid);
        when(embeddingService.embed("some knowledge")).thenReturn(embedding);

        persister.persistKnowledge("some knowledge");

        // verify consumer
        ArgumentCaptor<KnowledgeBaseJpaEntity> captor = ArgumentCaptor.forClass(KnowledgeBaseJpaEntity.class);
        verify(repository).save(captor.capture());
        KnowledgeBaseJpaEntity savedEntity = captor.getValue();
        assertThat(savedEntity.getUuid()).isEqualTo(uuid);
        assertThat(savedEntity.getEmbedding().toArray()).containsExactly(embedding);
    }
}
