package org.example.projekat.services;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Tag;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.repositories.dogadja_tag.DogadjajTagRepository;
import org.example.projekat.repositories.dogadjaj.DogadjRepository;
import org.example.projekat.repositories.tag.TagRepository;

import javax.inject.Inject;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import java.util.Arrays;
import java.util.List;

public class TagService {
    @Inject
    private TagRepository tagRepository;
    @Inject
    private DogadjajTagRepository dogadjajTagRepository;
    @Inject
    private DogadjRepository dogadjRepository;

    public List<Dogadjaj> getDogadjajiFromTag(String naziv){
        Tag tag = tagRepository.getTag(naziv);
        if(tag==null){
            throw new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji tag"))).build());

        }
        List<Integer> dogadjaji_ids =  dogadjajTagRepository.getDogadjajiFromTag(tag.getId());

        return dogadjRepository.getDogadjajiZaTag(dogadjaji_ids);
    }
}
