package br.com.financas.dto;

import br.com.financas.entity.CartaoCredito;
import br.com.financas.entity.Lancamentos;
import br.com.financas.entity.TipoLancamento;
import br.com.financas.utils.DateUtil;
import jakarta.json.bind.annotation.JsonbProperty;

public class LancamentoDTO {

	private Long id;

	private String dtLancamento;

	private Long tpLancamento;

	private String vlrLancamento;

	private Boolean parcelado;

	private String descricao;

	private Integer qtdParcelas;

	private Boolean isPgtoCartaoCredito;

	private Long cartaoCreditoId;

	@JsonbProperty
	private CartaoCredito cartaoCredito;

	private TipoLancamento tipoLancamento;

	public LancamentoDTO() {

	}

	public LancamentoDTO(Long id, String dtLancamento, Long tpLancamento, String vlrLancamento, Boolean parcelado,
			String descricao, Integer qtdParcelas, Boolean isPgtoCartaoCredito, Long cartaoCreditoId,
			CartaoCredito cartaoCredito, TipoLancamento tipoLancamento) {
		super();
		this.id = id;
		this.dtLancamento = dtLancamento;
		this.tpLancamento = tpLancamento;
		this.vlrLancamento = vlrLancamento;
		this.parcelado = parcelado;
		this.descricao = descricao;
		this.qtdParcelas = qtdParcelas;
		this.isPgtoCartaoCredito = isPgtoCartaoCredito;
		this.cartaoCreditoId = cartaoCreditoId;
		this.cartaoCredito = cartaoCredito;
		this.tipoLancamento = tipoLancamento;
	}

	public static LancamentoDTO LancamentoBuild(Lancamentos lancamento) throws Exception {
		LancamentoDTO dto = new LancamentoDTO();
		dto.setId(lancamento.getId());
		dto.setDtLancamento(DateUtil.dateToString((lancamento.getDtLancamento())));
		dto.setTpLancamento(lancamento.getTpLancamento().getId());
		dto.setVlrLancamento(lancamento.getVlrLancamento().toString());
		dto.setParcelado(lancamento.getParcelado());
		dto.setDescricao(lancamento.getDescricao());
		dto.setQtdParcelas(lancamento.getQtdParcelas());
		dto.setIsPgtoCartaoCredito(lancamento.getIsPgtoCartaoCredito());
		dto.setCartaoCredito(lancamento.getCartaoCredito());
		dto.setCartaoCreditoId(lancamento.getCartaoCredito().getId());
		return dto;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDtLancamento() {
		return dtLancamento;
	}

	public void setDtLancamento(String dtLancamento) {
		this.dtLancamento = dtLancamento;
	}

	public String getVlrLancamento() {
		return vlrLancamento;
	}

	public void setVlrLancamento(String vlrLancamento) {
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

	public Long getTpLancamento() {
		return tpLancamento;
	}

	public void setTpLancamento(Long tpLancamento) {
		this.tpLancamento = tpLancamento;
	}

	public Long getCartaoCreditoId() {
		return cartaoCreditoId;
	}

	public void setCartaoCreditoId(Long cartaoCreditoId) {
		this.cartaoCreditoId = cartaoCreditoId;
	}

	public TipoLancamento getTipoLancamento() {
		return tipoLancamento;
	}

	public void setTipoLancamento(TipoLancamento tipoLancamento) {
		this.tipoLancamento = tipoLancamento;
	}

	@Override
	public String toString() {
		return "LancamentoDTO [id=" + id + ", dtLancamento=" + dtLancamento + ", tpLancamento=" + tpLancamento
				+ ", vlrLancamento=" + vlrLancamento + ", parcelado=" + parcelado + ", descricao=" + descricao
				+ ", qtdParcelas=" + qtdParcelas + ", isPgtoCartaoCredito=" + isPgtoCartaoCredito + ", cartaoCreditoId="
				+ cartaoCreditoId + ", cartaoCredito=" + cartaoCredito + ", tipoLancamento=" + tipoLancamento + "]";
	}

}
