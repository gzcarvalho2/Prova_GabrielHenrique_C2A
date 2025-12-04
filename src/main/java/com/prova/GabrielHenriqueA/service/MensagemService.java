//package com.prova.GabrielHenriqueA.service;
//
//import com.prova.GabrielHenriqueA.config.MQConfig;
//import com.prova.GabrielHenriqueA.dto.MensagemDTO;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.messaging.handler.annotation.Payload;
//import org.springframework.stereotype.Service;
//
//@Service
//public class MensagemService {
//
//    @RabbitListener(queues = MQConfig.QUEUE_NAME)
//    public void receberMensagem(@Payload MensagemDTO mensagemDTO) {
//
//        if (mensagemDTO != null && mensagemDTO.getTexto() != null) {
//            String texto = mensagemDTO.getTexto();
//            int totalCaracteres = texto.length();
//
//            System.out.println("========================================");
//            System.out.println("Mensagem recebida: " + texto);
//            System.out.println("Contagem de caracteres: " + totalCaracteres);
//            System.out.println("========================================");
//        } else {
//            System.out.println("Mensagem vazia recebida.");
//        }
//    }
//}