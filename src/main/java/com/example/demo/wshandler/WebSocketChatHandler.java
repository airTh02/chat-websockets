package com.example.demo.wshandler;

import java.io.IOException;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class WebSocketChatHandler extends TextWebSocketHandler {

	@Override
	public void handleTextMessage(WebSocketSession sessao, TextMessage mensagem) throws IOException {
		System.out.println(mensagem.getPayload());
		sessao.sendMessage(new TextMessage("recebido: " + mensagem.getPayload()));
	}
}
