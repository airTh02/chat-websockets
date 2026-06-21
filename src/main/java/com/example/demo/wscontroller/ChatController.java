package com.example.demo.wscontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import com.example.demo.ws.entidade.ChatMensagemDTO;

@Controller
public class ChatController {

	@Autowired
	SimpMessagingTemplate simpMessagingTemplate;
	
	@MessageMapping("/enviar-mensagem")
	public ChatMensagemDTO enviarMensagem(ChatMensagemDTO mensagem) {
		System.out.println( "sala: " + mensagem.getIdDaSala() +" autor: " + mensagem.getAutor() + " mensagem: " + mensagem.getConteudo());
		String destinoDaMensagem =  "/topico/mensagens/" + mensagem.getIdDaSala();
		simpMessagingTemplate.convertAndSend(destinoDaMensagem, mensagem);
		return mensagem;
	}
}
