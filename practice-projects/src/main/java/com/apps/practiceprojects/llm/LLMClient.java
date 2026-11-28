package com.apps.practiceprojects.llm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Map;

@Service
public class LLMClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    @Value("${ollama.cofig.model}")
    private String model;

    public LLMClient(
            ObjectMapper objectMapper,
            @Value("${ollama.connect-timeout}") Duration connectTimeout,
            @Value("${ollama.read-timeout}") Duration readTimeout
    ) {
        this.objectMapper = objectMapper;

        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(connectTimeout)
                .build();
        JdkClientHttpRequestFactory requestFactory =
                new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(readTimeout);

        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:11434/api")
                .requestFactory(requestFactory)
                .build();
    }

    public <T> T generateStructuredOutput(
            String prompt,
            Map<String, Object> jsonSchema,
            Class<T> responseType
    ) {
        OllamaOptions options = new OllamaOptions(0f);
        OllamaRequest request = new OllamaRequest(model, prompt, options, false, jsonSchema);
        OllamaResponse response = restClient.post()
                .uri("/generate")
                .body(request)
                .retrieve()
                .body(OllamaResponse.class);
        if (response == null) {
            throw new IllegalStateException("Ollama returned an empty response");
        }

        System.out.println("Done reason: " + response.doneReason());

        try {
            return objectMapper.readValue(response.response(), responseType);
        } catch (JacksonException exception) {
            throw new IllegalStateException("Ollama returned invalid structured JSON", exception);
        }
    }

    public String generateSummary(String prompt) {
        OllamaOptions options = new OllamaOptions(0f);
        OllamaRequest request = new OllamaRequest(model, prompt, options, false, null);
        OllamaResponse response = restClient.post()
                .uri("/generate")
                .body(request)
                .retrieve()
                .body(OllamaResponse.class);

        if (response == null) {
            throw new IllegalStateException("Ollama returned an empty response");
        }

        return response.response();
    }

}
