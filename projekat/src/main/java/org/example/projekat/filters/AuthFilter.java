package org.example.projekat.filters;

import org.example.projekat.services.UserService;

import javax.inject.Inject;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
public class AuthFilter implements ContainerRequestFilter {

    @Inject
    private UserService userService;
    @Override
    public void filter(ContainerRequestContext containerRequestContext) throws IOException {

        if (!this.isAuthRequired(containerRequestContext)) {
            return;
        }
        try {
            String token = containerRequestContext.getHeaderString("Authorization");
            if(token != null && token.startsWith("Bearer ")) {
                token = token.replace("Bearer ", "");
                if (!this.userService.isAuth(token)) {
                    containerRequestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
                }
                String tip = userService.getTipFromToken(token);
                Integer id = userService.getIdFromToken(token);
                String email = userService.getEmailFormToken(token);
                String ime = userService.getImeFromToken(token);
                boolean status = userService.getStatusFromToken(token);

                containerRequestContext.setProperty("tip", tip);
                containerRequestContext.setProperty("id", id);
                containerRequestContext.setProperty("email", email);
                containerRequestContext.setProperty("ime", ime);
                containerRequestContext.setProperty("status", status);

            } else {

                containerRequestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).entity("Nedostaje ili je nevažeći Authorization header").build());
            }

        } catch (Exception e) {
            e.printStackTrace();
            containerRequestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).entity("Neautorizovan ili nevažeći token").build());
        }

    }

    private boolean isAuthRequired(ContainerRequestContext req) {
        if (req.getUriInfo().getPath().contains("login")) {
            return false;
        }
        String method = req.getMethod();
        String path = req.getUriInfo().getPath();


        if (method.equals("GET") && path.startsWith("kategorije")) {
            return false;
        }

//        List<Object> matchedResources = req.getUriInfo().getMatchedResources();
//        for (Object matchedResource : matchedResources) {
//            if (matchedResource instanceof PostResource) {
//                return true;
//            }
//            if (matchedResource instanceof CommentResource) {
//                return true;
//            }
//        }
//
//        return false;
        String putanja = req.getUriInfo().getPath();
        return putanja.contains("ems") ||
                putanja.startsWith("kategorije") ||
                putanja.startsWith("users")||
                putanja.contains("prijava");
    }
}
