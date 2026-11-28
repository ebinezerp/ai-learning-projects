package com.apps.practiceprojects.llm;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OllamaResponse(String response, @JsonProperty("done_reason") String doneReason) {
}
