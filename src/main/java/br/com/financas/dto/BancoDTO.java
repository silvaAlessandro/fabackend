package br.com.financas.dto;

import br.com.financas.entity.Banco;
import br.com.financas.utils.DateUtil;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BancoDTO extends DefaultDTO {

	private String limiteChequeEspecial;
	private String saldo;

	public BancoDTO(Long id, String nome, String descricao, String dtCriacao, String limiteChequeEspecial,
			String saldo) {
		super(id, nome, descricao, dtCriacao);
		this.limiteChequeEspecial = limiteChequeEspecial;
		this.saldo = saldo;
	}

	public BancoDTO() {

	}

	public String getLimiteChequeEspecial() {
		return limiteChequeEspecial;
	}

	public String getSaldo() {
		return saldo;
	}

	public void setLimiteChequeEspecial(String limiteChequeEspecial) {
		this.limiteChequeEspecial = limiteChequeEspecial;
	}

	public void setSaldo(String saldo) {
		this.saldo = saldo;
	}

	@Override
	public String toString() {
		return "BancoDTO [limiteChequeEspecial=" + limiteChequeEspecial + ", saldo=" + saldo + "]";
	}

	public static BancoDTO build(Banco banco) throws Exception {
		BancoDTO dto = new BancoDTO();
		dto.setDescricao(banco.getDescricao());
		dto.setDtCriacao(DateUtil.dateToString(banco.getDtCriacao()));
		dto.setId(banco.getId());
		dto.setLimiteChequeEspecial(banco.getLimiteChequeEspecial().toEngineeringString());
		dto.setSaldo(banco.getSaldo().toEngineeringString());
		dto.setNome(banco.getNome());

		return dto;
	}

}
