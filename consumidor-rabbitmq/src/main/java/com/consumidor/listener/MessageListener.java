package com.consumidor.listener;

import com.consumidor.model.PersonaDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private static final Logger logger = LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = "persona.queue")
    public void receiveMessage(PersonaDTO persona) {
        logger.info("========================================");
        logger.info("✅ MENSAJE RECIBIDO DE RABBITMQ");
        logger.info("📝 Nombre: {}", persona.getNombre());
        logger.info("💼 Profesión: {}", persona.getProfesion());
        logger.info("========================================");
    }
}