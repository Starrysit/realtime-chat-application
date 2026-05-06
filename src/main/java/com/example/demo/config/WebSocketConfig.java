package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker // Enables WebSocket message handling, backed by a message broker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // This is the URL where our React frontend will connect to establish the WebSocket tunnel
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // Allows frontend apps running on different ports to connect
                .withSockJS(); // Enables a fallback option if a browser doesn't support native WebSockets
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Messages sent from the client starting with "/app" will be routed to our message handling controllers
        registry.setApplicationDestinationPrefixes("/app");

        // Enables a simple memory-based message broker to carry messages back to the client on destinations prefixed with "/topic" or "/queue"
        registry.enableSimpleBroker("/topic", "/queue", "/user");

        // Defines a dedicated prefix for sending targeted messages to individual users
        registry.setUserDestinationPrefix("/user");
    }
}