package repoChat.backend.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import repoChat.backend.entity.MessageRole;

public record ChatMessageResponse(
        UUID id,
        MessageRole role,
        String content,
        List<CitationDto> citations,
        Instant createdAt) {
}
