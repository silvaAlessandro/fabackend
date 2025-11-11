package br.com.financas.services;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.BancoDTO;
import br.com.financas.dto.BandeiraDTO;
import br.com.financas.dto.CartaoCreditoDTO;
import br.com.financas.entity.Banco;
import br.com.financas.entity.Bandeira;
import br.com.financas.entity.CartaoCredito;
import br.com.financas.utils.DateUtil;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped
public class CartaoCreditoService {

	@Transactional
	public List<CartaoCreditoDTO> getListAll() throws Exception
	{
		List<CartaoCredito> lstCartaoCredito = CartaoCredito.listAll();
		List<CartaoCreditoDTO> retorno = lstCartaoCredito.stream()
				.map(a -> 
				{
					try {
						return new CartaoCreditoDTO(
								a.getId(),
								a.getNumeroCartao(),
								BandeiraDTO.build(a.getBandeira()), 
								BancoDTO.build(a.getBanco()),
								DateUtil.dateToString(a.getDtVencimentoCartao()),
								DateUtil.dateToString(a.getDtMelhorDiaCompra()),
								a.getVlrLimite().toString(),
								a.getBanco().getId(),
								a.getBandeira().getId());
					} catch (Exception e) {
						e.printStackTrace();
					}
					return null;
				}).collect(Collectors.toList()); 
		return retorno;
	}

	@Transactional
	public CartaoCredito create(CartaoCreditoDTO dto) throws Exception {
		try {
			CartaoCredito b = build(dto);
			b.persist();
			;
			return b;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao inserir CartaoCredito na base de dados" + e.getMessage());
		}
	}

	private CartaoCredito build(CartaoCreditoDTO dto) throws Exception {
		CartaoCredito b = new CartaoCredito();
		b.setId(dto.getId());
		b.setBanco(Banco.findById(dto.getIdBanco()));
		b.setBandeira(Bandeira.findById(dto.getIdBandeira()));
		b.setDtMelhorDiaCompra(DateUtil.stringToDate(dto.getDtMelhorDiaCompra()));
		b.setDtVencimentoCartao(DateUtil.stringToDate(dto.getDtVencimentoCartao()));
		b.setNumeroCartao(dto.getNumeroCartao());
		b.setVlrLimite(new BigDecimal(dto.getVlrLimite().replace(',', '.')));
		return b;
	}

	private CartaoCredito buildUpdate(CartaoCreditoDTO dto, CartaoCredito b) throws Exception {
		b.setBanco(Banco.findById(dto.getIdBanco()));
		b.setBandeira(Bandeira.findById(dto.getIdBandeira()));
		b.setDtMelhorDiaCompra(DateUtil.stringToDate(dto.getDtMelhorDiaCompra()));
		b.setDtVencimentoCartao(DateUtil.stringToDate(dto.getDtVencimentoCartao()));
		b.setNumeroCartao(dto.getNumeroCartao());
		b.setVlrLimite(new BigDecimal(dto.getVlrLimite().replace(',', '.')));
		return b;
	}

	@Transactional
	public MessageResponse update(CartaoCreditoDTO dto) throws Exception {
		try {
			CartaoCredito b = CartaoCredito.findById(dto.getId());
			buildUpdate(dto, b);
			b.persistAndFlush();
			return new MessageResponse("CartaoCredito alterado com sucesso", new Date());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao inserir CartaoCredito na base de dados" + e.getMessage());
		}
	}

	@Transactional
	public MessageResponse delete(Long id) throws Exception {
		try {
			CartaoCredito b = CartaoCredito.findById(id);
			b.delete();
			return new MessageResponse("CartaoCredito deletado com sucesso.", new Date());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao deletar CartaoCredito na base de dados" + e.getMessage());
		}
	}

	@Transactional
	public CartaoCreditoDTO getByID(Long id) throws Exception {
		return CartaoCreditoDTO.build(CartaoCredito.findById(id));
	}

}
