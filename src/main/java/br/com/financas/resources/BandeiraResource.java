package br.com.financas.resources;

import br.com.financas.dto.BandeiraDTO;
import br.com.financas.entity.Bandeira;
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
@Path("/api/bandeira")
@RequestScoped
public class BandeiraResource extends BaseResource<Bandeira> {

	@GET
	public Response getAllList() throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bandeiraService.getListAll()).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@GET
	@Path("/findByID")
	public Response getBandeiraByID(@QueryParam("id") Long id) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bandeiraService.getByID(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		} 
	}
	
	
	@POST
	public Response create(BandeiraDTO bandeiraDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.CREATED).entity(bandeiraService.create(bandeiraDTO)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
	@PUT
	public Response update(BandeiraDTO bandeiraDTO) throws Exception
	{
		try 
		{
			return Response.status(Response.Status.OK).entity(bandeiraService.update(bandeiraDTO)).build();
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
			return Response.ok(bandeiraService.delete(id)).build();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}
	
}
