package org.example.projekat.resources;

import org.example.projekat.services.TagService;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/tag")
public class TagResource {
    @Inject
    private TagService tagService;

    @GET
    @Path("/{naziv}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDogadjajiFromTag(@PathParam("naziv") String naziv){
        try {
            return Response.ok().entity(tagService.getDogadjajiFromTag(naziv)).build();

        }catch (WebApplicationException e){
            return e.getResponse();
        }catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().entity(e.getMessage()).build();
        }
    }


}
