package br.com.financas.resources;

import br.com.financas.services.BancoService;
import br.com.financas.services.BandeiraService;
import br.com.financas.services.CartaoCreditoService;
import br.com.financas.services.LancamentoService;
import br.com.financas.services.ReferenciaMensalService;
import br.com.financas.services.TipoLancamentoService;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class BaseResource<T extends PanacheEntityBase> {

	@Inject
	protected BancoService bancoService;

	@Inject
	protected BandeiraService bandeiraService;

	@Inject
	protected CartaoCreditoService cartaoCreditoService;

	@Inject
	protected TipoLancamentoService tipoLancamentoService;

	@Inject
	protected LancamentoService lancamentoService;

	@Inject
	protected ReferenciaMensalService referencialMensalService;

}
