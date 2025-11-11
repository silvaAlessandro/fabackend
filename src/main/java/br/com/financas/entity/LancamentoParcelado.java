package br.com.financas.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import br.com.financas.entity.embeddedID.LancamentoParceladoID;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity(name = "lancamento_parcelado")
public class LancamentoParcelado implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6487660181600629492L;
	@EmbeddedId
	private LancamentoParceladoID lancamentoParceladoID;

	@Column(name = "vlr_parcela")
	private BigDecimal vlrParcela;

	public LancamentoParcelado() {
		super();
	}

	public LancamentoParcelado(LancamentoParceladoID lancamentoParceladoID, BigDecimal vlrParcela) {
		this.lancamentoParceladoID = lancamentoParceladoID;
		this.vlrParcela = vlrParcela;
	}

	public LancamentoParceladoID getLancamentoParceladoID() {
		return lancamentoParceladoID;
	}

	public void setLancamentoParceladoID(LancamentoParceladoID lancamentoParceladoID) {
		this.lancamentoParceladoID = lancamentoParceladoID;
	}

	public BigDecimal getVlrParcela() {
		return vlrParcela;
	}

	public void setVlrParcela(BigDecimal vlrParcela) {
		this.vlrParcela = vlrParcela;
	}

	@Override
	public String toString() {
		return "LancamentoParcelado{" + "lancamentoParceladoID=" + lancamentoParceladoID + ", vlrParcela=" + vlrParcela
				+ '}';
	}

}
