package br.com.financas.entity.embeddedID;

import java.io.Serializable;

import br.com.financas.entity.Lancamentos;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class LancamentoParceladoID implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6523342242792512164L;

	@Column(name = "seq")
	private Integer sequencial;

	@Column(name = "fk_lancamento")
	private Lancamentos lancamento;

	public LancamentoParceladoID(Integer sequencial, Lancamentos lancamento) {
		super();
		this.sequencial = sequencial;
		this.lancamento = lancamento;
	}

	public Integer getSequencial() {
		return sequencial;
	}

	public Lancamentos getLancamento() {
		return lancamento;
	}

	public void setSequencial(Integer sequencial) {
		this.sequencial = sequencial;
	}

	public void setLancamento(Lancamentos lancamento) {
		this.lancamento = lancamento;
	}

	@Override
	public String toString() {
		return "LancamentoParceladoID [sequencial=" + sequencial + ", lancamento=" + lancamento + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((lancamento == null) ? 0 : lancamento.hashCode());
		result = prime * result + ((sequencial == null) ? 0 : sequencial.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LancamentoParceladoID other = (LancamentoParceladoID) obj;
		if (lancamento == null) {
			if (other.lancamento != null)
				return false;
		} else if (!lancamento.equals(other.lancamento))
			return false;
		if (sequencial == null) {
			if (other.sequencial != null)
				return false;
		} else if (!sequencial.equals(other.sequencial))
			return false;
		return true;
	}
	
}
