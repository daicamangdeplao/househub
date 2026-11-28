package org.codenot.househub;

import dev.langchain4j.model.chat.ChatModel;
import org.codenot.househub.advisor.service.knowledgemanagement.Importer;
import org.junit.jupiter.api.Test;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class MainTests {

    @MockitoBean
    private Importer importer;

    @MockitoBean
    private ChatModel chatModel;

    @MockitoBean
    private EmbeddingModel embeddingModel;

    @Test
    void contextLoads() {
    }

}
