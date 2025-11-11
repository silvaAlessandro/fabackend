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

@Entity(name = "lancamentos")
public class Lancamentos extends PanacheEntityBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name = "dt_lancamento")
	private Date dtLancamento;

	@Column(name = "fk_tp_lancamento")
	private TipoLancamento tpLancamento;

	@Column(name = "vlr_lancamento")
	private BigDecimal vlrLancamento;

	@Column(name = "is_parcelado")
	private Boolean parcelado = Boolean.FALSE;

	@Column(name = "descricao")
	private String descricao;

	@Column(name = "qtd_parcelas")
	private Integer qtdParcelas;

	@Column(name = "is_pgto_cartao_credito")
	private Boolean isPgtoCartaoCredito = Boolean.TRUE;

	@Column(name = "fk_cartao_credito")
	private CartaoCredito cartaoCredito;

	public Lancamentos() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Lancamentos(Long id, Date dtLancamento, TipoLancamento tpLancamento, BigDecimal vlrLancamento,
			Boolean parcelado, String descricao, Integer qtdParcelas, Boolean isPgtoCartaoCredito,
			CartaoCredito cartaoCredito) {
		super();
		this.id = id;
		this.dtLancamento = dtLancamento;
		this.tpLancamento = tpLancamento;
		this.vlrLancamento = vlrLancamento;
		this.parcelado = parcelado;
		this.descricao = descricao;
		this.qtdParcelas = qtdParcelas;
		this.isPgtoCartaoCredito = isPgtoCartaoCredito;
		this.cartaoCredito = cartaoCredito;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDtLancamento() {
		return dtLancamento;
	}

	public void setDtLancamento(Date dtLancamento) {
		this.dtLancamento = dtLancamento;
	}

	public BigDecimal getVlrLancamento() {
		return vlrLancamento;
	}

	public void setVlrLancamento(BigDecimal vlrLancamento) {
		this.vlrLancamento = vlrLancamento;
	}

	public Boolean getParcelado() {
		return parcelado;
	}

	public void setParcelado(Boolean parcelado) {
		this.parcelado = parcelado;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Integer getQtdParcelas() {
		return qtdParcelas;
	}

	public void setQtdParcelas(Integer qtdParcelas) {
		this.qtdParcelas = qtdParcelas;
	}

	public Boolean getIsPgtoCartaoCredito() {
		return isPgtoCartaoCredito;
	}

	public void setIsPgtoCartaoCredito(Boolean isPgtoCartaoCredito) {
		this.isPgtoCartaoCredito = isPgtoCartaoCredito;
	}

	public CartaoCredito getCartaoCredito() {
		return cartaoCredito;
	}

	public void setCartaoCredito(CartaoCredito cartaoCredito) {
		this.cartaoCredito = cartaoCredito;
	}

	public TipoLancamento getTpLancamento() {
		return tpLancamento;
	}

	public void setTpLancamento(TipoLancamento tpLancamento) {
		this.tpLancamento = tpLancamento;
	}

	@Override
	public String toString() {
		return "Lancamentos [id=" + id + ", dtLancamento=" + dtLancamento + ", tpLancamento=" + tpLancamento
				+ ", vlrLancamento=" + vlrLancamento + ", parcelado=" + parcelado + ", descricao=" + descricao
				+ ", qtdParcelas=" + qtdParcelas + ", isPgtoCartaoCredito=" + isPgtoCartaoCredito + ", cartaoCredito="
				+ cartaoCredito + "]";
	}

}
