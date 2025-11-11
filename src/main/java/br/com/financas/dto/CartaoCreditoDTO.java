package br.com.financas.dto;

import br.com.financas.entity.CartaoCredito;
import br.com.financas.utils.DateUtil;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CartaoCreditoDTO {

	private Long id;

	private String numeroCartao;

	@JsonbProperty
	private BancoDTO banco;

	@JsonbProperty
	private BandeiraDTO bandeira;

	private Long idBandeira;

	private Long idBanco;

	private String dtVencimentoCartao;

	private String dtMelhorDiaCompra;

	private String vlrLimite;

	public CartaoCreditoDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CartaoCreditoDTO(Long id, String numeroCartao, BandeiraDTO bandeira, BancoDTO banco,
			String dtVencimentoCartao, String dtMelhorDiaCompra, String vlrLimite, Long idBanco, Long idBandeira) {
		super();
		this.id = id;
		this.numeroCartao = numeroCartao;
		this.bandeira = bandeira;
		this.banco = banco;
		this.dtVencimentoCartao = dtVencimentoCartao;
		this.dtMelhorDiaCompra = dtMelhorDiaCompra;
		this.vlrLimite = vlrLimite;
		this.idBanco = idBanco;
		this.idBandeira = idBandeira;
	}
	
	public CartaoCreditoDTO(Long id, String numeroCartao, Long idBandeira, Long idBanco,
			String dtVencimentoCartao, String dtMelhorDiaCompra, String vlrLimite) {
		super();
		this.id = id;
		this.numeroCartao = numeroCartao;
		this.idBanco = idBanco;
		this.idBandeira = idBandeira;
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

	public BandeiraDTO getBandeira() {
		return bandeira;
	}

	public void setBandeira(BandeiraDTO bandeira) {
		this.bandeira = bandeira;
	}

	public BancoDTO getBanco() {
		return banco;
	}

	public void setBanco(BancoDTO banco) {
		this.banco = banco;
	}

	public String getDtVencimentoCartao() {
		return dtVencimentoCartao;
	}

	public void setDtVencimentoCartao(String dtVencimentoCartao) {
		this.dtVencimentoCartao = dtVencimentoCartao;
	}

	public String getDtMelhorDiaCompra() {
		return dtMelhorDiaCompra;
	}

	public void setDtMelhorDiaCompra(String dtMelhorDiaCompra) {
		this.dtMelhorDiaCompra = dtMelhorDiaCompra;
	}

	public String getVlrLimite() {
		return vlrLimite;
	}

	public void setVlrLimite(String vlrLimite) {
		this.vlrLimite = vlrLimite;
	}

	public Long getIdBandeira() {
		return idBandeira;
	}

	public void setIdBandeira(Long idBandeira) {
		this.idBandeira = idBandeira;
	}

	public Long getIdBanco() {
		return idBanco;
	}

	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}

	@Override
	public String toString() {
		return "CartaoCreditocartao [id=" + id + ", numeroCartao=" + numeroCartao + ", bandeira=" + bandeira
				+ ", banco=" + banco + ", dtVencimentoCartao=" + dtVencimentoCartao + ", dtMelhorDiaCompra="
				+ dtMelhorDiaCompra + ", vlrLimite=" + vlrLimite + "]";
	}

	public static CartaoCreditoDTO build(CartaoCredito cartao) throws Exception {

		CartaoCreditoDTO b = new CartaoCreditoDTO();
		b.setId(cartao.getId());
		b.setBanco(BancoDTO.build(cartao.getBanco()));
		b.setBandeira(BandeiraDTO.build(cartao.getBandeira()));
		b.setDtMelhorDiaCompra(DateUtil.dateToString(cartao.getDtMelhorDiaCompra()));
		b.setDtVencimentoCartao(DateUtil.dateToString(cartao.getDtVencimentoCartao()));
		b.setNumeroCartao(cartao.getNumeroCartao());
		b.setVlrLimite(cartao.getVlrLimite().toString());
		b.setIdBanco(cartao.getBanco().getId());
		b.setIdBandeira(cartao.getBandeira().getId());
		return b;
	}

}
