package com.productor.productor.controller;

import com.productor.productor.config.RabbitMQConfig;
import com.productor.productor.model.PersonaDTO;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mensajes")
public class MessageController {

    private static final Logger logger = LoggerFactory.getLogger(MessageController.class);
    private final RabbitTemplate rabbitTemplate;

    public MessageController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/enviar")
    public ResponseEntity enviarMensaje(@Valid @RequestBody PersonaDTO persona) {
        try {
            rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_NAME, persona);
            logger.info("Mensaje enviado a RabbitMQ: {}", persona);
            return ResponseEntity.ok("Mensaje enviado exitosamente: " + persona.getNombre());
        } catch (Exception e) {
            logger.error("Error al enviar mensaje: ", e);
            return ResponseEntity.internalServerError()
                    .body("Error al enviar mensaje: " + e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity health() {
        return ResponseEntity.ok("Productor funcionando correctamente");
    }
}