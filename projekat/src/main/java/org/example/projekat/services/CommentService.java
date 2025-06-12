package org.example.projekat.services;

import org.example.projekat.dto.PagKomentari;
import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Komentar;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.repositories.comment.CommentRep;
import org.example.projekat.repositories.dogadjaj.DogadjRepository;

import javax.inject.Inject;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import java.util.Arrays;
import java.util.List;

public class CommentService {

    @Inject
    CommentRep commentRep;
    @Inject
    private DogadjRepository dogadjRepository;

    public PagKomentari getComments(Integer id, int page, int size){
        int pocetak =(page-1)*size;
        long ukupno = commentRep.countComments(id);
        List<Komentar> kom =  this.commentRep.getComments(id,size,pocetak);
        PagKomentari pag = new PagKomentari();
        pag.setKomentari(kom);
        pag.setUkupno(ukupno);
        return pag;
    }

    public Komentar addComment(Integer id,Komentar komentar){
        Dogadjaj dogadjaj = dogadjRepository.findDogadjaj(id);
        if (dogadjaj==null){
            throw  new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji taj dogadjaj"))).build());
        }
        return this.commentRep.addKomentar(id,komentar);
    }
    public void dodajLike(int id,int id_komentara) {
        Dogadjaj dogadjaj = dogadjRepository.findDogadjaj(id);
        if (dogadjaj==null){
            throw  new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji taj dogadjaj"))).build());
        }
        commentRep.dodajLike(id_komentara);
    }

    public void dodajDislike(int id,int id_komentara) {
        Dogadjaj dogadjaj = dogadjRepository.findDogadjaj(id);
        if (dogadjaj==null){
            throw  new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji taj dogadjaj"))).build());
        }

        commentRep.dodajDislike(id_komentara);
    }

    public Komentar getComment(int id) {
//        Dogadjaj dogadjaj = dogadjRepository.findDogadjaj(id);
//        if (dogadjaj==null){
//            throw  new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji taj dogadjaj"))).build());
//        }

        return commentRep.getComment(id);
    }

}
