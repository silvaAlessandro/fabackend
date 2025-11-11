package br.com.financas.resources;

import br.com.financas.dto.CartaoCreditoDTO;
import br.com.financas.entity.CartaoCredito;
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
@Path("/api/cartao")
@RequestScoped
public class CartaoCreditoResources extends BaseResource<CartaoCredito> {

	@GET
	public Response getAllList() throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(cartaoCreditoService.getListAll()).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@GET
	@Path("/findByID")
	public Response getBandeiraByID(@QueryParam("id") Long id) throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(cartaoCreditoService.getByID(id)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@POST
	public Response create(CartaoCreditoDTO bandeiraDTO) throws Exception {
		try {
			return Response.status(Response.Status.CREATED).entity(cartaoCreditoService.create(bandeiraDTO)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@PUT
	public Response update(CartaoCreditoDTO bandeiraDTO) throws Exception {
		try {
			return Response.status(Response.Status.OK).entity(cartaoCreditoService.update(bandeiraDTO)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

	@DELETE
	public Response delete(@QueryParam("id") Long id) throws Exception {
		try {
			return Response.ok(cartaoCreditoService.delete(id)).build();
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e.getMessage());
		}
	}

}
