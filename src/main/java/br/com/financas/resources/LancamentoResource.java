package br.com.financas.resources;

import br.com.financas.dto.LancamentoDTO;
import br.com.financas.entity.Lancamentos;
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
@Path("/api/lancamento")
@RequestScoped
public class LancamentoResource extends BaseResource<Lancamentos> {

	@GET
	public Response getAllList() throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(lancamentoService.getListAll()).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@GET
	@Path("/findByID")
	public Response getLancamentoByID(@QueryParam("id") Long id) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(lancamentoService.getByID(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@POST
	public Response create(LancamentoDTO lancamentoDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.CREATED).entity(lancamentoService.create(lancamentoDTO)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
	@PUT
	public Response update(LancamentoDTO lancamentoDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(lancamentoService.update(lancamentoDTO)).build();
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
			return Response.ok(lancamentoService.delete(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
}
