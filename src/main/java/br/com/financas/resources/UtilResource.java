package br.com.financas.resources;

import br.com.financas.services.TipoReceitaDespesaService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/api/util")
@RequestScoped
public class UtilResource {
	
	@Inject
	private TipoReceitaDespesaService service;
	
	@GET
	@Path("/listReceitaDespesa")
	public Response getAllList() throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(service.listaTipoReceitaDespesa()).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}

}
