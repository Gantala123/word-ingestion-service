package com.radware.config;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

public class RabbitMQConfigTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(TestConfig.class, RabbitMQConfig.class);

    @Test
    public void testRabbitMQBeans() {
        contextRunner.run(context -> {
            assertThat(context).hasSingleBean(TopicExchange.class);
            assertThat(context).hasSingleBean(Queue.class);
            assertThat(context).hasSingleBean(Binding.class);
            assertThat(context).hasSingleBean(Jackson2JsonMessageConverter.class);
            assertThat(context).hasSingleBean(RabbitTemplate.class);
            
            TopicExchange exchange = context.getBean(TopicExchange.class);
            assertThat(exchange.getName()).isEqualTo(RabbitMQConfig.EXCHANGE_NAME);
            
            Queue queue = context.getBean(Queue.class);
            assertThat(queue.getName()).isEqualTo(RabbitMQConfig.QUEUE_NAME);
        });
    }
    
    @Configuration
    static class TestConfig {
        @Bean
        public ConnectionFactory connectionFactory() {
            return mock(ConnectionFactory.class);
        }
    }
}