package br.com.financas.resources;

import br.com.financas.dto.TipoLancamentoDTO;
import br.com.financas.entity.TipoLancamento;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/api/tpLancamento")
@RequestScoped
public class TipoLancamentoResource extends BaseResource<TipoLancamento> {

	@GET
	public Response getAllList() throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(tipoLancamentoService.getListAll()).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@GET
	@Path("/findByID")
	public Response getTipoLancamentoByID(@QueryParam("id") Long id) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(tipoLancamentoService.getByID(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@POST
	public Response create(TipoLancamentoDTO bandeiraDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.CREATED).entity(tipoLancamentoService.create(bandeiraDTO)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
	@PUT
	public Response update(TipoLancamentoDTO bandeiraDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(tipoLancamentoService.update(bandeiraDTO)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
	
	@DELETE
	public Response delete(@QueryParam("id") Long id) throws Exception
	{
		try 
		{
			return Response.ok(tipoLancamentoService.delete(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
}
