package org.example.projekat.resources;

import org.example.projekat.dto.*;
import org.example.projekat.entities.Kategorija;
import org.example.projekat.entities.User;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.services.KategorijaService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.container.ContainerRequestContext;

import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.util.Arrays;
import java.util.List;

@Path("/kategorije")
public class KategorijaResource {
    @Inject
    private KategorijaService kategorijaService;
    @Context
    private ContainerRequestContext request;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public PagKategorije getAllKategorije(@QueryParam("page") @DefaultValue("1") int page,
                                          @QueryParam("size") @DefaultValue("10") int size){

        return kategorijaService.getAllKategorije(page,size);
    }

    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public PagDogadjajiZaKategoriju getAllKategorije(@PathParam("id") String naziv,
                                                     @QueryParam("page") @DefaultValue("1") int page,
                                                     @QueryParam("size") @DefaultValue("10") int size)
    {

        return kategorijaService.getDogadjajiZaKategoriju(naziv,page,size);
    }

    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces({MediaType.APPLICATION_JSON})
    public Response dodajKategoriju(@Valid Kategorija kategorija)
    {
        try {
            Kategorija dodat = kategorijaService.addKategorija(kategorija);
            if(dodat !=null ){
                return Response.ok(dodat).build();
            }else{
                return Response.status(Response.Status.BAD_REQUEST).entity("Greška prilikom dodavanja.").build();
            }
        } catch (WebApplicationException e) {
                return e.getResponse();
        }

    }

    @Path("/{naziv}")
    @PUT
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response updateKategorija(@Valid Kategorija kategorija, @PathParam("naziv") String naziv){
        try {

            kategorijaService.updateKategorija(kategorija,naziv);
            return Response.ok(Response.Status.NO_CONTENT).build();
        }catch (WebApplicationException e){
            return e.getResponse();
        }
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Greška prilikom ažuriranja kategorije").build();
        }

    }
    @Path("/{naziv}")
    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteKategorija(@PathParam("naziv") String naziv){
        try {

            boolean uslov = kategorijaService.deleteKategorija(naziv);
            if(uslov)
                return Response.ok(Response.Status.NO_CONTENT).build();
            else {
                //return Response.status(Response.Status.BAD_REQUEST).entity("Ne mozete brsati kategoriju sa koju postoji dogadjaj").build();
                return Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne mozete brsati kategoriju sa koju postoji dogadjaj"))).build();

            }
        }catch (WebApplicationException e){
            return e.getResponse();
        }
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Greška prilikom ažuriranja kategorije").build();
        }
    }

    @GET
    @Path("/count")
    @Produces(MediaType.APPLICATION_JSON)
    public long countKategorije() {
        return kategorijaService.countKategorije();
    }

}
