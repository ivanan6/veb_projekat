package org.example.projekat.resources;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.services.DogadjajService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Path("/dogadjaj/ems")
public class DogadjajResource {
    @Inject
    private DogadjajService dogadjajService;
    @Context
    private ContainerRequestContext request;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaji(@QueryParam("page") @DefaultValue("1") int page,
                                 @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok(this.dogadjajService.getAllDogadjaji(page,size)).build();
    }
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response kreirajDogadjaj(@Valid Dogadjaj dogadjaj) {
        String regex = "^\\s*([\\w\\s]+)(\\s*,\\s*[\\w\\s]+)*\\s*$";

        if (!dogadjaj.getTagoviTekst().matches(regex)) {
            return Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Nije dobar format tagova"))).build();
        }
        List<String> tagovi = Arrays.stream(dogadjaj.getTagoviTekst().split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        dogadjaj.setAuthor((String) request.getProperty("ime"));
        dogadjaj.setTagoviLista(tagovi);
        return Response.ok().entity(this.dogadjajService.kreirajDogadjaj(dogadjaj)).build() ;
    }




    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaj(@PathParam("id") int id) {
        Dogadjaj dogadjaj = dogadjajService.getDogadj(id);
        if (dogadjaj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }


        return Response.ok(dogadjaj).build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateDogadjaj(@PathParam("id") int id, Dogadjaj dogadjaj) {

        Dogadjaj existing = dogadjajService.getDogadj(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        List<String> tagovi = Arrays.stream(dogadjaj.getTagoviTekst().split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
        dogadjaj.setTagoviLista(tagovi);
        dogadjaj.setId(existing.getId());
        Dogadjaj d = dogadjajService.updateDogadjaj(dogadjaj);



        return Response.ok(d).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteDogadjaj(@PathParam("id") int id) {

        Dogadjaj existing = dogadjajService.getDogadj(id);
        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        dogadjajService.deleteDogadjaj(id);

        return Response.noContent().build(); // 204 No Content
    }

    @Path("/pretraga")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaji(@QueryParam("q") String query,
            @QueryParam("page") @DefaultValue("1") int page,
                                 @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok(this.dogadjajService.pretraziDogadjaje(query,page,size)).build();
    }


}
