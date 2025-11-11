package br.com.financas.entity;

import java.io.Serializable;
import java.util.Date;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.security.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "usuario")
@User
public class Usuario extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3696995427794383484L;

	@Id
	@Column(name = "login")
	private String login;

	@Column(name = "password")
	private String senha;

	@Column(name = "dt_criacao")
	private Date dtRegistro;

	@Column(name = "descricao")
	private String descricao;

	public Usuario(String login, String senha, Date dtRegistro, String descricao) {
		super();
		this.login = login;
		this.senha = senha;
		this.dtRegistro = dtRegistro;
		this.descricao = descricao;
	}

	public Usuario() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getLogin() {
		return login;
	}

	public String getSenha() {
		return senha;
	}

	public Date getDtRegistro() {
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

	public void setDtRegistro(Date dtRegistro) {
		this.dtRegistro = dtRegistro;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	@Override
	public String toString() {
		return "Usuario [login=" + login + ", senha=" + senha + ", dtRegistro=" + dtRegistro + ", descricao="
				+ descricao + "]";
	}

}
