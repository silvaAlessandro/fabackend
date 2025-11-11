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

@Entity(name = "cartao_credito")
public class CartaoCredito extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2230850044975920460L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name = "numero_cartao")
	private String numeroCartao;

	@Column(name = "fk_bandeira")
	private Bandeira bandeira;

	@Column(name = "fk_banco")
	private Banco banco;

	@Column(name = "dt_vencimento")
	private Date dtVencimentoCartao;

	@Column(name = "dt_melhor_dia_compra")
	private Date dtMelhorDiaCompra;

	@Column(name = "vlr_limite")
	private BigDecimal vlrLimite;

	public CartaoCredito() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CartaoCredito(Long id, String numeroCartao, Bandeira bandeira, Banco banco, Date dtVencimentoCartao,
			Date dtMelhorDiaCompra, BigDecimal vlrLimite) {
		super();
		this.id = id;
		this.numeroCartao = numeroCartao;
		this.bandeira = bandeira;
		this.banco = banco;
		this.dtVencimentoCartao = dtVencimentoCartao;
		this.dtMelhorDiaCompra = dtMelhorDiaCompra;
		this.vlrLimite = vlrLimite;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumeroCartao() {
		return numeroCartao;
	}

	public void setNumeroCartao(String numeroCartao) {
		this.numeroCartao = numeroCartao;
	}

	public Bandeira getBandeira() {
		return bandeira;
	}

	public void setBandeira(Bandeira bandeira) {
		this.bandeira = bandeira;
	}

	public Banco getBanco() {
		return banco;
	}

	public void setBanco(Banco banco) {
		this.banco = banco;
	}

	public Date getDtVencimentoCartao() {
		return dtVencimentoCartao;
	}

	public void setDtVencimentoCartao(Date dtVencimentoCartao) {
		this.dtVencimentoCartao = dtVencimentoCartao;
	}

	public Date getDtMelhorDiaCompra() {
		return dtMelhorDiaCompra;
	}

	public void setDtMelhorDiaCompra(Date dtMelhorDiaCompra) {
		this.dtMelhorDiaCompra = dtMelhorDiaCompra;
	}

	public BigDecimal getVlrLimite() {
		return vlrLimite;
	}

	public void setVlrLimite(BigDecimal vlrLimite) {
		this.vlrLimite = vlrLimite;
	}

	@Override
	public String toString() {
		return "CartaoCredito [id=" + id + ", numeroCartao=" + numeroCartao + ", bandeira=" + bandeira + ", banco="
				+ banco + ", dtVencimentoCartao=" + dtVencimentoCartao + ", dtMelhorDiaCompra=" + dtMelhorDiaCompra
				+ ", vlrLimite=" + vlrLimite + "]";
	}

}
