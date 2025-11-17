package com.example.rabbit_consumer;

import com.example.rabbit_consumer.config.RabbitMqConfig;
import com.example.rabbit_consumer.models.Color;
import com.example.rabbit_consumer.models.Shape;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class Consumer {
    @RabbitListener(queues = RabbitMqConfig.SHAPE_QUEUE)
    public void consumeShapeMessage(Shape shape) {
           log.info("Received Shape Message: {}", shape);

    }

    @RabbitListener(queues = RabbitMqConfig.COLOR_QUEUE)
    public void consumeColorMessage(Color color) {
        log.info("Received Color Message: {}", color);
    }
}
