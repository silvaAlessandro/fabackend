package br.com.financas.dto;

public class UsuarioDTO {

	private String login;

	private String senha;

	private String dtRegistro;

	private String descricao;

	public UsuarioDTO(String login, String senha, String dtRegistro, String descricao) {
		super();
		this.login = login;
		this.senha = senha;
		this.dtRegistro = dtRegistro;
		this.descricao = descricao;
	}

	public String getLogin() {
		return login;
	}

	public String getSenha() {
		return senha;
	}

	public String getDtRegistro() {
		return dtRegistro;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public void setDtRegistro(String dtRegistro) {
		this.dtRegistro = dtRegistro;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	@Override
	public String toString() {
		return "UsuarioDTO [login=" + login + ", senha=" + senha + ", dtRegistro=" + dtRegistro + ", descricao="
				+ descricao + "]";
	}

}
