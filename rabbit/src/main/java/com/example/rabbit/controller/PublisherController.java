package com.example.rabbit.controller;

import com.example.rabbit.config.RabbitMqConfig;
import com.example.rabbit.model.Color;
import com.example.rabbit.model.Shape;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/publisher")
public class PublisherController {

    @Autowired
    RabbitTemplate rabbitTemplate;

    @PostMapping("/color")
    public String publishColor(@RequestBody Color color) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.ExCHANGE_NAME, RabbitMqConfig.ROUTING_COLOR_KEY, color);
        return "Message published to both queues";
    }
    @PostMapping("/shape")
    public String publishShape(@RequestBody Shape shape) {
        rabbitTemplate.convertAndSend(RabbitMqConfig.ExCHANGE_NAME, RabbitMqConfig.ROUTING_SHAPE_KEY, shape);
        return "Message published to both queues";
    }
}
