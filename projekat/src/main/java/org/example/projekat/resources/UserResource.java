package org.example.projekat.resources;

import org.example.projekat.dto.UserDto;
import org.example.projekat.entities.User;
import org.example.projekat.request.LoginRequest;
import org.example.projekat.services.UserService;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/users")
public class UserResource {
    @Inject
    private UserService userService;

    @Context
    private ContainerRequestContext request;


//    @PostConstruct
//    public void setup() {
//        System.out.println("postConstruct UserResource");
//
//        userService.dodajAdminaAkoNePostoji();
//    }

    @POST
    @Path("/login")
    @Produces({MediaType.APPLICATION_JSON})
    public Response login(@Valid LoginRequest loginRequest)
    {
        Map<String, String> response = new HashMap<>();
        try {
            String jwt = this.userService.login(loginRequest.getEmail(), loginRequest.getLozinka());
            if (jwt == null) {
                response.put("message", "These credentials do not match our records");
                return Response.status(422, "Unprocessable Entity").entity(response).build();
            }

            response.put("jwt", jwt);

            return Response.ok(response).build();
        }catch (WebApplicationException e){
            return e.getResponse();
        }

    }


    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces({MediaType.APPLICATION_JSON})
    public Response dodajKorisnika(@Valid User user)
    {
        if(!request.getProperty("tip").equals("admin"))
            return Response.status(Response.Status.UNAUTHORIZED).entity("Samo admin dodaje korisnike").build();
        if(userService.getUser(user)!=null){
            return Response.status(Response.Status.BAD_REQUEST).entity("Email vec postoji").build();
        }
        if(!user.getRole().equals("admin") && !user.getRole().equals("event creator"))
            return Response.status(Response.Status.BAD_REQUEST).entity("Rola mora biti admin ili event creator").build();
        User dodat = userService.dodajUsera(user);
        if(dodat !=null ){
            return Response.ok(dodat).build();
        }else{
            return Response.status(Response.Status.BAD_REQUEST).entity("Greška prilikom dodavanja.").build();
        }
    }

    @GET
    @Produces({MediaType.APPLICATION_JSON})
    public Response getAllUsers(@QueryParam("page") @DefaultValue("1") int page,
                                @QueryParam("size") @DefaultValue("10") int size){
        if(request.getProperty("tip").equals("admin"))
            return Response.ok(userService.getAllUsers(page, size)).build();
        else{
            return Response.status(Response.Status.UNAUTHORIZED).entity("Samo admin pristupa korisnicima").build();
        }
    }

    @PUT
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateKorisnik(User user){
        if(!request.getProperty("tip").equals("admin"))
            return Response.status(Response.Status.UNAUTHORIZED).entity("Samo admin moze da menja korisnike").build();
        try {
            UserDto u = userService.getUser(user);
            if(u!=null && !u.getEmail().equals(user.getEmail())){
                return Response.status(Response.Status.BAD_REQUEST).entity("Email vec postoji").build();
            }
            userService.updateUser(user);
            return Response.ok(Response.Status.NO_CONTENT).build();
        }catch (WebApplicationException e){
            return e.getResponse();
        }
        catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Greška prilikom ažuriranja korisnika").build();
        }

    }
    @PATCH
    @Path("/{id}/status")
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateKorisnik(@PathParam("id") int id, @QueryParam("status") boolean status){
        if(!request.getProperty("tip").equals("admin"))
            return Response.status(Response.Status.UNAUTHORIZED).entity("Samo admin moze da menja korisnike").build();
        try {
            if(userService.promeniStatus(id,status))
                return Response.ok().build();
            else {
                return Response.status(Response.Status.FORBIDDEN).entity("adminu se ne menja status").build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Greška prilikom ažuriranja statusa").build();
        }

    }
}
