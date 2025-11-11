package br.com.financas.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import br.com.financas.config.messages.MessageResponse;
import br.com.financas.dto.ReferenciaMensalDTO;
import br.com.financas.dto.ReferenciaMensalItensDTO;
import br.com.financas.entity.ReferenciaMensal;
import br.com.financas.entity.ReferenciaMensalItens;
import br.com.financas.entity.TipoReceitaDespesa;
import br.com.financas.utils.FinancasUtils;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

@RequestScoped

public class ReferenciaMensalService {

	@Transactional
	public List<ReferenciaMensalDTO> getListAll() throws Exception {
		List<ReferenciaMensal> lstLancamento = ReferenciaMensal.listAll();
		List<ReferenciaMensalDTO> retorno = lstLancamento.stream().map(a -> {
			try {
				return new ReferenciaMensalDTO(a.getId(), a.getMes(), a.getAno(), a.getDescricao(),
						ReferenciaMensalDTO.buildListItens(a.getItens()));
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println(e.getMessage());
			}
			return null;
		}).collect(Collectors.toList());
		return retorno;
	}

	@Transactional
	public ReferenciaMensal create(ReferenciaMensalDTO dto) throws Exception {
		try {
			ReferenciaMensal b = build(dto, Boolean.TRUE);
			b.persist();
			return b;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao inserir ReferenciaMensal na base de dados" + e.getMessage());
		}
	}

	private ReferenciaMensal build(ReferenciaMensalDTO dto, Boolean isCreate) throws Exception {
		ReferenciaMensal b = new ReferenciaMensal();

		if (!isCreate) {
			b.setId(dto.getId());
		}
		b.setAno(dto.getAno());
		b.setMes(dto.getMes());
		b.setDescricao(dto.getDescricao());
		b.setItens(buildListItens(dto.getItens(), b));

		return b;
	}

	@Transactional
	public MessageResponse update(ReferenciaMensalDTO dto) throws Exception {
		try {
			ReferenciaMensal b = ReferenciaMensal.findById(dto.getId());
			buildUpdate(b, dto);
			b.persistAndFlush();
			return new MessageResponse("ReferenciaMensal alterado com sucesso", new Date());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao inserir ReferenciaMensal na base de dados" + e.getMessage());
		}
	}
	
	
	@Transactional
	public void deleteReferencialItens(List<ReferenciaMensalItens> lst)
	{
		for(ReferenciaMensalItens obj : lst)
		{
			obj.delete();
		}
	}
	
	@Transactional
	public MessageResponse delete(Long id) throws Exception {
		try {
			ReferenciaMensal b = ReferenciaMensal.findById(id);
			b.delete();
			return new MessageResponse("ReferenciaMensal deletado com sucesso.", new Date());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Error ao deletar ReferenciaMensal na base de dados" + e.getMessage());
		}
	}

	@Transactional
	public ReferenciaMensalDTO getByID(Long id) throws Exception {
		return ReferenciaMensalDTO.build(ReferenciaMensal.findById(id));
	}

	public static List<ReferenciaMensalItens> buildListItens(List<ReferenciaMensalItensDTO> lst,
			ReferenciaMensal refMensal) {
		List<ReferenciaMensalItens> retorno = lst.stream().map(a -> {
			try {
				return new ReferenciaMensalItens(a.getId(), refMensal, a.getNome(),
						TipoReceitaDespesa.getTipoReceitaDespesa(a.getTipoReceitaDespesaId()), a.getValor());
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println(e.getMessage());
			}
			return null;
		}).collect(Collectors.toList());

		return retorno;
	}

	public ReferenciaMensal buildUpdate(ReferenciaMensal ref, ReferenciaMensalDTO dto) {
		ref.setAno(dto.getAno());
		ref.setDescricao(dto.getDescricao());
		ref.setMes(dto.getMes());
		ref.setItens(buildListItensUpdate(dto.getItens(), ref));

		return ref;
	}

	public List<ReferenciaMensalItens> buildListItensUpdate(List<ReferenciaMensalItensDTO> lst, ReferenciaMensal refMensal) {
		deleteReferencialItens(refMensal.getItens());
		refMensal.setItens(buildListItens(lst, refMensal));
		List<ReferenciaMensalItens> itens = new ArrayList<ReferenciaMensalItens>();
		if(FinancasUtils.isNotNull(refMensal.getItens()))
		{
			itens = refMensal.getItens();
			itens.stream().filter(iten -> {
				
				try 
				{
					for(ReferenciaMensalItensDTO dto : lst) 
					{
						if(iten.getId().equals(dto.getId())) 
						{
							iten.setNome(dto.getNome());
							iten.setReceitaDespesa(TipoReceitaDespesa.getTipoReceitaDespesa(dto.getTipoReceitaDespesaId()));
							iten.setValor(dto.getValor());
							lst.remove(dto);
						}
					}
					return false;
				}
				catch(Exception e)
				{
					e.printStackTrace();
					
				}
				return false;
			}).collect(Collectors.toList());
			itens.addAll(buildListItens(lst, refMensal));
		}

		return itens;
	}

}
