package org.example.projekat.resources;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Komentar;
import org.example.projekat.services.CommentService;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/comments")
public class CommentResource {
    @Inject
    private CommentService commentService;


    @Path("/{id}")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Komentar createComment(@PathParam("id") Integer id, @Valid Komentar kom) {
        return this.commentService.addComment(id, kom);
    }

    @Path("/{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getComments(@PathParam("id") Integer id, @QueryParam("page") @DefaultValue("1") int page,
                                @QueryParam("size") @DefaultValue("10") int size) {
        return Response.ok(this.commentService.getComments(id,page,size)).build();
    }

    @PATCH
    @Path("/{id}/like")
    @Produces(MediaType.APPLICATION_JSON)
    public Response like(@PathParam("id") int id_komentara,@QueryParam("dog")int id, @Context HttpServletRequest reqest) {

        HttpSession session = reqest.getSession();
        String kuki = "lajk_com" + id_komentara;
        if(session.getAttribute(kuki)==null){
            commentService.dodajLike(id,id_komentara);
            session.setAttribute(kuki,true);
        }
        Komentar komentar = commentService.getComment(id_komentara);

        return Response.ok(komentar).build();
    }


    @PATCH
    @Path("/{id}/dislike")
    @Produces(MediaType.APPLICATION_JSON)
    public Response dislike(@PathParam("id") int id_komentara,@QueryParam("dog")int id, @Context HttpServletRequest reqest) {

        HttpSession session = reqest.getSession();
        String kuki = "dislike_com" + id_komentara;
        if(session.getAttribute(kuki)==null){
            commentService.dodajDislike(id,id_komentara);
            session.setAttribute(kuki,true);
        }

        Komentar komentar = commentService.getComment(id_komentara);

        return Response.ok(komentar).build();
    }

}
