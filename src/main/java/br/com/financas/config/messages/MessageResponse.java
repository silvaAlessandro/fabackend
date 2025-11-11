package br.com.financas.config.messages;

import java.util.Date;

public class MessageResponse {

	private String mensagem;
	private Date dtResponse;

	public MessageResponse(String mensagem, Date dtResponse) {
		super();
		this.mensagem = mensagem;
		this.dtResponse = dtResponse;
	}

	public String getMensagem() {
		return mensagem;
	}

	public Date getDtResponse() {
		return dtResponse;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public void setDtResponse(Date dtResponse) {
		this.dtResponse = dtResponse;
	}

}
