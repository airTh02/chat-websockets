package com.example.demo.ws.entidade;

import java.time.LocalDateTime;

public class ChatMensagemDTO {

	private String conteudo;
	private String autor;
	private String idDaSala;
	private LocalDateTime horario;
	
	public String getConteudo() {
		return conteudo;
	}
	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public String getIdDaSala() {
		return idDaSala;
	}
	public void setIdDaSala(String idDaSala) {
		this.idDaSala = idDaSala;
	}
	public LocalDateTime getHorario() {
		return horario;
	}
	public void setHorario(LocalDateTime horario) {
		this.horario = horario;
	}
}
