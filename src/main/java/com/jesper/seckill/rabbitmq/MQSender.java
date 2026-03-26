package com.jesper.seckill.rabbitmq;

import com.jesper.seckill.redis.RedisService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

/**
 * Created by jiangyunxiong on 2018/5/29.
 */
@Service
public class MQSender {

    private static Logger log = LoggerFactory.getLogger(MQSender.class);

    @Autowired(required = false)
    AmqpTemplate amqpTemplate;

    @Autowired(required = false)
    ConnectionFactory connectionFactory;

    private volatile boolean mqAvailable = true;

    @PostConstruct
    public void init() {
        if (connectionFactory == null || amqpTemplate == null) {
            mqAvailable = false;
            log.warn("RabbitMQ connection factory or template not available, MQ disabled");
        }
    }

    public void sendTopic(Object message) {
        if (!mqAvailable) {
            log.warn("RabbitMQ not available, skipping sendTopic message: {}", message);
            return;
        }
        try {
            String msg = RedisService.beanToString(message);
            log.info("send topic message:" + msg);
            amqpTemplate.convertAndSend(MQConfig.TOPIC_EXCHANGE, "topic.key1", msg + "1");
            amqpTemplate.convertAndSend(MQConfig.TOPIC_EXCHANGE, "topic.key2", msg + "2");
        } catch (Exception e) {
            mqAvailable = false;
            log.error("Failed to send topic message, MQ disabled", e);
        }
    }

    public void sendSeckillMessage(SeckillMessage message) {
        if (!mqAvailable) {
            log.warn("RabbitMQ not available, skipping seckill message: {}", message);
            return;
        }
        try {
            String msg = RedisService.beanToString(message);
            log.info("send message:" + msg);
            amqpTemplate.convertAndSend(MQConfig.QUEUE, msg);
        } catch (Exception e) {
            mqAvailable = false;
            log.error("Failed to send seckill message, MQ disabled", e);
        }
    }
}
