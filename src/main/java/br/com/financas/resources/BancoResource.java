package br.com.financas.resources;



import br.com.financas.dto.BancoDTO;
import br.com.financas.entity.Banco;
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
@Path("/api/banco")
@RequestScoped
public class BancoResource extends BaseResource<Banco> {

	@GET
	public Response getAllListBanco() throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bancoService.getListAll()).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@GET
	@Path("/findByID")
	public Response getBancoByID(@QueryParam("id") Long id) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bancoService.getByID(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@POST
	public Response create(BancoDTO banco) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.CREATED).entity(bancoService.createBanco(banco)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
	@PUT
	public Response update(BancoDTO dto) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bancoService.update(dto)).build();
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
			return Response.ok(bancoService.delete(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
}
