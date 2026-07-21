package kz.flowai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Входящее сообщение пользователя для AI-ассистента сайта.
 */
public class ChatRequest {

    @NotBlank(message = "Сообщение не может быть пустым")
    @Size(max = 2000, message = "Сообщение слишком длинное")
    private String message;

    /**
     * Идентификатор сессии/диалога — чтобы бэкенд мог держать контекст беседы.
     */
    private String sessionId;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
