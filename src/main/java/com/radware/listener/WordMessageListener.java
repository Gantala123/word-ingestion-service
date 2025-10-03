package com.radware.listener;

import com.radware.model.WordMessage;
import com.radware.service.WordCountService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WordMessageListener {

    private final WordCountService wordCountService;

    @Autowired
    public WordMessageListener(WordCountService wordCountService) {
        this.wordCountService = wordCountService;
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue-name}")
    public void receiveMessage(WordMessage message) {
        wordCountService.processWordMessage(message);
    }
}