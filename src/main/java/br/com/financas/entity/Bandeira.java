package br.com.financas.entity;

import java.io.Serializable;
import java.util.Date;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "bandeira_cartao")
public class Bandeira extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7624585611556002041L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name = "nome")
	private String nome;

	@Column(name = "descricao")
	private String descricao;

	@Column(name = "dt_criacao")
	private Date dtCriacao;

	public Bandeira(Long id, String nome, String descricao, Date dtCriacao) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.dtCriacao = dtCriacao;
	}

	public Bandeira(String nome, String descricao, Date dtCriacao) {
		super();
		this.nome = nome;
		this.descricao = descricao;
		this.dtCriacao = dtCriacao;
	}

	public Bandeira() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getDtCriacao() {
		return dtCriacao;
	}

	public void setDtCriacao(Date dtCriacao) {
		this.dtCriacao = dtCriacao;
	}

	@Override
	public String toString() {
		return "Bandeira [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", dtCriacao=" + dtCriacao + "]";
	}

}
