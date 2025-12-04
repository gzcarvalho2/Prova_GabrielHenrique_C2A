package com.prova.GabrielHenriqueA.controller;

import com.prova.GabrielHenriqueA.config.MQConfig;
import com.prova.GabrielHenriqueA.dto.MensagemDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/mensagem")
public class MensagemController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/enviarmensagem")
    public String enviarMensagem(@RequestBody MensagemDTO mensagemDTO){
        rabbitTemplate.convertAndSend(MQConfig.QUEUE_NAME, mensagemDTO);

        return "Mensagem enviada para a fila!";
    }
}