package com.example.rabbit_consumer.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String EXCHANGE = "example.exchange";
    public static final String SHAPE_QUEUE = "shape.queue";
    public static final String COLOR_QUEUE = "color.queue";
    public static final String ROUTING_SHAPE = "shape.key";
    public static final String ROUTING_COLOR = "color.key";

    @Bean
    public Queue shapeQueue() {
        return new Queue(SHAPE_QUEUE, true);
    }

    @Bean
    public Queue colorQueue() {
        return new Queue(COLOR_QUEUE, true);
    }

    @Bean
    public TopicExchange topicExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Binding shapeBinding(Queue shapeQueue, TopicExchange topicExchange) {
        return BindingBuilder.bind(shapeQueue).to(topicExchange).with(ROUTING_SHAPE);
    }

    @Bean
    public Binding colorBinding(Queue colorQueue, TopicExchange topicExchange) {
        return BindingBuilder.bind(colorQueue).to(topicExchange).with(ROUTING_COLOR);
    }

    @Bean
    public MessageConverter messageConverter() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();  // Soporte extra (JavaTime, etc.)
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);

        return new Jackson2JsonMessageConverter(mapper);
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter messageConverter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter);
        return factory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }
}

