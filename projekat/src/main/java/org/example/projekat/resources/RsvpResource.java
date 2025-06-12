package org.example.projekat.resources;

import org.example.projekat.services.RsvpService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

@Path("/rsvp")
public class RsvpResource {
    @Inject
    private RsvpService service;

    @Path("/{id}")
    @GET
    public long getBrojPrijava(@PathParam("id") int id){
        return service.brojPrijava(id);
    }
}
