package tsg.dev.llmintphase2.ai;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import tsg.dev.llmintphase2.tools.WeatherService;

@Service
public class ChatAssistant {

    private static final Logger logger = LoggerFactory.getLogger(ChatAssistant.class);

    public static final String CHAT_MEMORY_CONVERSATION_ID_KEY = "chat_memory_conversation_id";
    public static final String CHAT_MEMORY_RETRIEVE_SIZE_KEY = "chat_memory_response_size";

    private final ChatClient chatClient;

    public ChatAssistant(ChatClient.Builder modelBuilder) {
        this.chatClient = modelBuilder.defaultSystem("""
            You are a helpful assistant that answers questions based on the conversation history.
            If you don't know the answer, say you don't know.
            Your answers should be concise and to the point.
            Today's date is {current_date}.
            """)
        .build();
    }

    public String chat(String chatId, String userMessageContent) {
        logger.info("Received question: {}", userMessageContent);
        return this.chatClient.prompt()
                .system(s -> s.param("current_date", LocalDate.now().toString()))
                .user(userMessageContent)
                .tools(new WeatherService())
                .advisors(a -> a
                        .param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 100))
                .call().content();
    }

}