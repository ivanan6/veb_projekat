package org.example.projekat.resources;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.services.DogadjajService;

import javax.inject.Inject;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.*;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.awt.*;

@Path("/dogadjaj/public")
public class DogadjajPublicResource {
    @Inject
    private DogadjajService dogadjajService;

    @Inject
    private ContainerRequestContext request;
    @Path("/new")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjajiNajnoviji() {
        return Response.ok(this.dogadjajService.getNajnoviji()).build();
    }
    @Path("/most_views")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjajiNajposeceniji() {
        return Response.ok(this.dogadjajService.getNajposeceniji()).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaj(@PathParam("id") int id, @Context HttpServletRequest reqest) {
        Dogadjaj dogadjaj = dogadjajService.getDogadj(id);
        if (dogadjaj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        HttpSession session = reqest.getSession();
        String kuki = "prviPutPogledao" + id;
        if(session.getAttribute(kuki)==null){
            dogadjajService.dodajPregled(id);
            session.setAttribute(kuki,true);
            dogadjaj.setBrojPosetioca(dogadjaj.getBrojPosetioca()+1);
        }

        return Response.ok(dogadjaj).build();
    }

    @Path("/pretraga")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaji(@QueryParam("q") String query,
                                 @QueryParam("page") @DefaultValue("1") int page,
                                 @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok(this.dogadjajService.pretraziDogadjaje(query,page,size)).build();
    }

    @PATCH
    @Path("/{id}/like")
    @Produces(MediaType.APPLICATION_JSON)
    public Response like(@PathParam("id") int id, @Context HttpServletRequest reqest) {
        Dogadjaj dogadjaj = dogadjajService.getDogadj(id);
        int count = dogadjaj.getLikeCount();
        if (dogadjaj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        HttpSession session = reqest.getSession();
        String kuki = "lajk" + id;
        if(session.getAttribute(kuki)==null){
            dogadjajService.dodajLike(id);
            session.setAttribute(kuki,true);
            dogadjaj.setLikeCount(count+1);
        }

        return Response.ok(dogadjaj).build();
    }


    @PATCH
    @Path("/{id}/dislike")
    @Produces(MediaType.APPLICATION_JSON)
    public Response dislike(@PathParam("id") int id, @Context HttpServletRequest reqest) {
        Dogadjaj dogadjaj = dogadjajService.getDogadj(id);
        int count = dogadjaj.getLikeCount();
        if (dogadjaj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        HttpSession session = reqest.getSession();
        String kuki = "dislajk" + id;
        if(session.getAttribute(kuki)==null){
            dogadjajService.dodajDislike(id);
            session.setAttribute(kuki,true);
            dogadjaj.setDislikeCount(count+1);
        }

        return Response.ok(dogadjaj).build();
    }

    @POST
    @Path("/{id}/prijava")
    @Produces(MediaType.APPLICATION_JSON)
    public Response prijava(@PathParam("id") int id) {
        Dogadjaj dogadjaj = dogadjajService.getDogadj(id);
        if (dogadjaj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        String ulogovan = request.getProperty("tip").toString();
        String email = request.getProperty("email").toString();
        try {
            if(ulogovan.equals("user")){
                long broj = dogadjajService.prijava(id,email,dogadjaj);
                return Response.ok(broj).build();
            }else{
                return Response.status(Response.Status.FORBIDDEN).build();
            }

        }catch (WebApplicationException e) {
            return e.getResponse();
        }
    }

    @Path("/max_reactions")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMaxReakcije() {
        return Response.ok(this.dogadjajService.getMaxReakcija()).build();
    }

    @Path("/more/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjaji(@PathParam("id") int id) {
        try {
            return Response.ok(this.dogadjajService.getSrodniDogadjaji(id)).build();
        }catch (WebApplicationException e){
            return e.getResponse();
        }

    }

}
