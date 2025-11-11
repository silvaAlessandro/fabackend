package br.com.financas.entity.embeddedID;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ReferenciaMensalID implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3364248490715969189L;
	@Column(name = "mes_referencia")
	private String mesReferencia;
	@Column(name = "ano_referencia")
	private Integer anoReferencia;
	
	
	private ReferenciaMensalID(String mesReferencia, Integer anoReferencia) {
		super();
		this.mesReferencia = mesReferencia;
		this.anoReferencia = anoReferencia;
	}

	public static ReferenciaMensalID build(String mes, Integer ano)
	{
		return new ReferenciaMensalID(mes, ano);
	}

	public String getMesReferencia() {
		return mesReferencia;
	}

	public void setMesReferencia(String mesReferencia) {
		this.mesReferencia = mesReferencia;
	}

	public Integer getAnoReferencia() {
		return anoReferencia;
	}

	public void setAnoReferencia(Integer anoReferencia) {
		this.anoReferencia = anoReferencia;
	}

	@Override
	public int hashCode() {
		return Objects.hash(anoReferencia, mesReferencia);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReferenciaMensalID other = (ReferenciaMensalID) obj;
		return Objects.equals(anoReferencia, other.anoReferencia) && Objects.equals(mesReferencia, other.mesReferencia);
	}

	@Override
	public String toString() {
		return "ReferenciaMensalID [mesReferencia=" + mesReferencia + ", anoReferencia=" + anoReferencia + "]";
	}

}
