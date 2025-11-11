package br.com.financas.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity(name = "banco")
public class Banco extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1522768163577784081L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(name = "nome")
	private String nome;
	
	@Column(name = "descricao")
	private String descricao;
	
	@Column(name = "dt_criacao")
	private Date dtCriacao;
	
	@Column(name = "limite_cq_espcial")
	private BigDecimal limiteChequeEspecial;
	
	@Column(name = "saldo")
	private BigDecimal saldo;

	public Banco(Long id, String nome, String descricao, Date dtCriacao, BigDecimal limiteChequeEspecial,
			BigDecimal saldo) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.dtCriacao = dtCriacao;
		this.limiteChequeEspecial = limiteChequeEspecial;
		this.saldo = saldo;
	}
	
	public Banco() {
		super();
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

	public BigDecimal getLimiteChequeEspecial() {
		return limiteChequeEspecial;
	}

	public void setLimiteChequeEspecial(BigDecimal limiteChequeEspecial) {
		this.limiteChequeEspecial = limiteChequeEspecial;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	@Override
	public String toString() {
		return "Banco [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", dtCriacao=" + dtCriacao
				+ ", limiteChequeEspecial=" + limiteChequeEspecial + ", saldo=" + saldo + "]";
	}
}
