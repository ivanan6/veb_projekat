package org.example.projekat.services;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;

import org.example.projekat.dto.PagUser;
import org.example.projekat.dto.UserDto;
import org.example.projekat.entities.User;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.repositories.user.UserRep;
import org.apache.commons.codec.digest.DigestUtils;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Singleton;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Singleton
public class UserService {

    @Inject
    UserRep userRepository;
    private final Algorithm algorithm = Algorithm.HMAC256("tajni_kljuc");

    public String login(String email, String lozinka){
        String hesirano = DigestUtils.sha256Hex(lozinka);

        User user = this.userRepository.getUser(email);
        if (user==null || !user.getSifra().equals(hesirano)){
            return null;
        }
        if(!user.getStatus())
            throw  new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Status je neaktivan"))).build());
        Date izdato = new Date();
        //Date istice = new Date(izdato.getTime()+ 24*60*60*1000);
        //lgorithm algorithm = Algorithm.HMAC256("tajni_kljuc");
        return JWT.create().withIssuedAt(izdato).withSubject(email) .withClaim("tip", user.getRole()).withClaim("id",user.getId()).withClaim("ime",user.getIme()).withClaim("status",user.getStatus()).sign(algorithm);
    }
    public void updateUser(User user){
        List<String> greske = new ArrayList<>();

        if (user.getIme() != null && user.getIme().isEmpty()) {
            greske.add("Ime ne sme biti prazno.");
        }

        if (user.getPrezime() != null && user.getPrezime().isEmpty()) {
            greske.add("Prezime ne sme biti prazno.");
        }

        if (user.getEmail() != null) {
            if (user.getEmail().isEmpty()) {
                greske.add("Email ne sme biti prazan.");
            } else if (!user.getEmail().contains("@")) {
                greske.add("Email nije validan.");
            }
        }

        if (user.getRole() != null && user.getRole().isEmpty()) {
            greske.add("Tip korisnika ne sme biti prazan.");
        }

        if (!greske.isEmpty()) {
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(greske)).build()
            );
        }
        userRepository.updateUser(user);
    }

    public boolean promeniStatus(int id, boolean status){

        return userRepository.promeniStatus(id, status);
    }

    public User dodajUsera(User user){
        user.setSifra(DigestUtils.sha256Hex(user.getSifra()));
        user.setStatus(true);
        User u =userRepository.addUser(user);
        if (u==null) return null;
        return u;

    }


    public UserDto getUser(User user){
        User u = userRepository.getUser(user.getEmail());
        if(u==null) return null;
        return toDTO(u);
    }

    public PagUser getAllUsers(int page, int size){
        int pocetak = (page-1)*size;
        List<User> us = userRepository.getAllUsers(size,pocetak);
        PagUser pag = new PagUser();
        long ukupno = userRepository.counUsers();
        pag.setUsers(us);
        pag.setUkupno(ukupno);
        return pag;
    }

    public UserDto toDTO(User u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());
        dto.setEmail(u.getEmail());
        dto.setIme(u.getIme());
        dto.setPrezime(u.getPrezime());
        dto.setAktivan(u.getStatus());
        dto.setTip(u.getRole());
        return dto;
    }

    public boolean isAuth(String token){

        try {
            if (token == null) {
                System.out.println("Token je null ili prazan.");
                return false;
            }
            //Algorithm algorithm = Algorithm.HMAC256("tajni_kljuc");
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT decodedJWT = verifier.verify(token);
            return true;
        } catch (JWTVerificationException e) {

            System.out.println("Nevalidan token: " + e.getMessage());
            return false;
        }

    }

    public String getTipFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
            return jwt.getClaim("tip").asString();
        } catch (Exception e) {
            return null;
        }
    }
    public String getImeFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
            return jwt.getClaim("ime").asString();
        } catch (Exception e) {
            return null;
        }
    }

    public Integer getIdFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
            return jwt.getClaim("id").asInt();
        } catch (Exception e) {
            return null;
        }
    }

    public String getEmailFormToken(String token) {
        try {
            DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
            return jwt.getSubject();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean getStatusFromToken(String token) {
        try {
            DecodedJWT jwt = JWT.require(algorithm).build().verify(token);
            return jwt.getClaim("status").asBoolean();
        } catch (Exception e) {
            return false;
        }
    }


    public void dodajAdminaAkoNePostoji() {
        if (userRepository.getUser("a_ivana@gmail.com") == null) {
            User admin = new User(
                    "a_ivana@gmail.com",
                    "Ivana",
                    "Nikolić",
                    "admin",
                    true,
                    DigestUtils.sha256Hex("123")
            );
            userRepository.addUser(admin);
            System.out.println("admin korisnik dodat!");
        } else {
            System.out.println("admin već postoji.");
        }
    }

}
