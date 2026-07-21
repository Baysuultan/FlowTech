package kz.flowai.service;

import kz.flowai.model.ChatMessage;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Сервис AI-ассистента сайта.
 * <p>
 * Сейчас работает как rule-based движок с базой знаний о компании,
 * но спроектирован так, чтобы {@link #callExternalAiProvider} можно было
 * заменить реальным вызовом внешнего LLM (например, Anthropic Messages API)
 * без изменения контроллера.
 */
@Service
public class AiChatService {

    private final Map<String, List<ChatMessage>> sessions = new ConcurrentHashMap<>();

    public String newSessionId() {
        return UUID.randomUUID().toString();
    }

    public String ask(String sessionId, String userMessage) {
        List<ChatMessage> history = sessions.computeIfAbsent(sessionId, id -> new CopyOnWriteArrayList<>());
        history.add(new ChatMessage(ChatMessage.Role.USER, userMessage));

        String reply = generateReply(userMessage, history);

        history.add(new ChatMessage(ChatMessage.Role.ASSISTANT, reply));
        return reply;
    }

    public List<ChatMessage> history(String sessionId) {
        return sessions.getOrDefault(sessionId, List.of());
    }

    // ------------------------------------------------------------------
    // Логика генерации ответа
    // ------------------------------------------------------------------

    private String generateReply(String rawMessage, List<ChatMessage> history) {
        String text = rawMessage.toLowerCase(Locale.forLanguageTag("ru"));

        if (containsAny(text, "цена", "стоимост", "сколько стоит", "прайс")) {
            return "Стоимость внедрения ИИ зависит от задачи: чат-бот для сайта, "
                    + "автоматизация обработки заявок или полноценная интеграция ИИ в CRM. "
                    + "Оставьте заявку через форму ниже — рассчитаем стоимость под ваш проект.";
        }
        if (containsAny(text, "чат-бот", "чатбот", "бот для сайта", "ассистент")) {
            return "Мы разрабатываем AI-чат-ботов для сайтов и мессенджеров: консультируют клиентов, "
                    + "квалифицируют заявки и работают в связке с вашей CRM 24/7.";
        }
        if (containsAny(text, "crm", "срм", "автоматизац")) {
            return "Внедряем ИИ в CRM и внутренние системы: авто-классификация обращений, "
                    + "предиктивная аналитика по клиентам, автоматическое заполнение карточек сделок.";
        }
        if (containsAny(text, "срок", "как быстро", "сколько времени")) {
            return "Типовой пилотный проект — от 2 до 4 недель, полноценная интеграция — от 1 до 3 месяцев "
                    + "в зависимости от сложности процессов.";
        }
        if (containsAny(text, "привет", "здравствуй", "добрый день", "добрый вечер")) {
            return "Здравствуйте! Я AI-ассистент. Расскажите, какую задачу бизнеса хотите автоматизировать "
                    + "с помощью ИИ — подскажу подходящее решение.";
        }
        if (containsAny(text, "контакт", "связаться", "позвонить", "телефон")) {
            return "Проще всего оставить заявку в форме на странице — мы свяжемся с вами в течение рабочего дня.";
        }

        return "Спасибо за вопрос! Мы помогаем бизнесу внедрять ИИ: чат-боты, автоматизация процессов, "
                + "интеграция с CRM и аналитика на основе машинного обучения. "
                + "Уточните, пожалуйста, какая задача вас интересует, или оставьте заявку — обсудим детали лично.";
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Точка расширения: сюда подключается вызов внешнего LLM-провайдера
     * (например, Anthropic Messages API) вместо rule-based логики выше.
     * Оставлено как заготовка, чтобы не завязывать каркас на конкретный ключ/провайдера.
     */
    private String callExternalAiProvider(List<ChatMessage> history) {
        throw new UnsupportedOperationException(
                "Подключите здесь вызов внешнего AI API (например, Anthropic Messages API)");
    }
}
