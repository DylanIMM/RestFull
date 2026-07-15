package recursos;


import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import modelo.entities.Persona;
import modelo.servicios.PersonaService;

@Path("/personas")
public class RecursoPersona {
	
	private PersonaService servicio;

	public RecursoPersona() {
		servicio = new PersonaService();
	}

	@Path("/listar")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response todos() {
		return Response.ok(servicio.listar()).build();
	}

	@Path("/buscar/{cedula}")
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response buscar(@PathParam("cedula") String cedula) {
		Persona p = servicio.buscarPorCedula(cedula);
		if (p != null) {
			return Response.ok(p).build();
		}
		return Response.status(Response.Status.NOT_FOUND)
				.entity("{\"error\":\"Persona no encontrada con la cédula proporcionada\"}").build();
	}

	@Path("/add")
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response add(Persona p) {
		try {
			servicio.agregarCiudadano(p);
			return Response.status(Response.Status.CREATED).entity(p).build();
		} catch (Exception e) {
			return Response.status(Response.Status.BAD_REQUEST)
					.entity("{\"error\":\"" + e.getMessage() + "\"}").build();
		}
	}

	@Path("/update")
	@PUT
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response update(Persona p) {
		try {
			servicio.actualizarRegistro(p);
			return Response.ok(p).build();
		} catch (Exception e) {
			return Response.status(Response.Status.BAD_REQUEST)
					.entity("{\"error\":\"" + e.getMessage() + "\"}").build();
		}
	}

	@Path("/delete/{id}")
	@DELETE
	@Produces(MediaType.APPLICATION_JSON)
	public Response delete(@PathParam("id") int id) {
		try {
			servicio.darDeBaja(id);
			return Response.ok().entity("{\"mensaje\":\"Persona eliminada correctamente\"}").build();
		} catch (Exception e) {
			return Response.status(Response.Status.BAD_REQUEST)
					.entity("{\"error\":\"" + e.getMessage() + "\"}").build();
		}
	}
}