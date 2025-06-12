package org.example.projekat.services;

import org.example.projekat.dto.*;
import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.DogadjajTag;
import org.example.projekat.entities.Kategorija;
import org.example.projekat.entities.Tag;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.repositories.dogadja_tag.DogadjajTagRepository;
import org.example.projekat.repositories.dogadjaj.DogadjRepository;
import org.example.projekat.repositories.dogadjaj_poseta.DogadjajPoseta;
import org.example.projekat.repositories.kategorija.KategorijaRepository;
import org.example.projekat.repositories.rsvp.RsvpRep;
import org.example.projekat.repositories.tag.TagRepository;


import javax.inject.Inject;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DogadjajService {
    @Inject
    private KategorijaRepository kategorijaRepository;
    @Inject
    private DogadjRepository dogadjRepository;
    @Inject
    private TagRepository tagRepository;
    @Inject
    private DogadjajTagRepository dogadjajTagRepository;

    @Inject
    private DogadjajPoseta dogadjajPoseta;
    @Inject
    private RsvpRep rsvpRep;


    public PagDogadjaji getAllDogadjaji(int page, int size){
        int pocetak = (page-1)*size;

        List<DogadjajiDto> dog = dogadjRepository.getDogadjaji(size,pocetak).stream().map(this::toDogadjajiDto).collect(Collectors.toList());
        PagDogadjaji pag = new PagDogadjaji();
        pag.setUkupno(dogadjRepository.countDogadjaj());
        pag.setDogadjaji(dog);

        return pag;
    }

    public PagDogadjaji pretraziDogadjaje(String query, int page, int size){
        int pocetak = (page-1)*size;
        List<DogadjajiDto> dog = dogadjRepository.findDogadjaji(query,size,pocetak).stream().map(this::toDogadjajiDto).collect(Collectors.toList());
        PagDogadjaji pag = new PagDogadjaji();
        pag.setUkupno(dogadjRepository.countDogadjajSearch(query));
        pag.setDogadjaji(dog);
        return pag;
    }



    public Dogadjaj kreirajDogadjaj(Dogadjaj dogadjaj){
        Kategorija kategorija1 = kategorijaRepository.getKategorija(dogadjaj.getKategorija());
        if(kategorija1==null){
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji kategorija"))).build()
            );
        }

        Dogadjaj d = dogadjRepository.createDogadjaj(dogadjaj);

        for (String tagNaziv : dogadjaj.getTagoviLista()) {
            Tag tag = tagRepository.getTag(tagNaziv);
            if (tag == null) {
                tag = new Tag();
                tag.setNaziv(tagNaziv);
                tagRepository.createTag(tag);
            }
            dogadjajTagRepository.createTagDogadjaj(dogadjaj.getId(), tag.getId());
        }
        return d;

    }

    public Dogadjaj getDogadj(int id){
        Dogadjaj dogadjaj = dogadjRepository.findDogadjaj(id);
        if(dogadjaj==null) return null;
        List<Integer> tagoviId = dogadjajTagRepository.findTagsForDogadjaj(id);
        List<String> tagovi = tagRepository.getNazivTagovi(tagoviId);
        dogadjaj.setTagoviLista(tagovi);
        String tagoviTekst = String.join(", ", tagovi);
        dogadjaj.setTagoviTekst(tagoviTekst);
        return dogadjaj;
    }


    public void deleteDogadjaj(int id){
        dogadjajTagRepository.obrisiTagoveDogadjaja(id);
        dogadjRepository.deleteDogadjaj(id);
    }


    private DogadjajiDto toDogadjajiDto(Dogadjaj dogadjaj) {
        if (dogadjaj == null) {
            return null;
        }

        DogadjajiDto dto = new DogadjajiDto();
        dto.setId(dogadjaj.getId());
        dto.setTitle(dogadjaj.getTitle());
        dto.setVremeKreiranja(dogadjaj.getVremeKreiranja());
        dto.setAuthor(dogadjaj.getAuthor());

        return dto;
    }

    public Dogadjaj updateDogadjaj(Dogadjaj dogadjaj){
        Kategorija kategorija1 = kategorijaRepository.getKategorija(dogadjaj.getKategorija());
        if(kategorija1==null){
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji kategorija"))).build()
            );
        }
        Dogadjaj d = dogadjRepository.updateDogadjaj(dogadjaj);
        dogadjajTagRepository.obrisiTagoveDogadjaja(dogadjaj.getId());
        for (String tagNaziv : dogadjaj.getTagoviLista()) {
            Tag tag = tagRepository.getTag(tagNaziv);
            if (tag == null) {
                tag = new Tag();
                tag.setNaziv(tagNaziv);
                tagRepository.createTag(tag);
            }
            dogadjajTagRepository.createTagDogadjaj(dogadjaj.getId(), tag.getId());
        }
        List<Integer> tagoviId = dogadjajTagRepository.findTagsForDogadjaj(dogadjaj.getId());
        List<String> tagovi = tagRepository.getNazivTagovi(tagoviId);
        String tagoviTekst = String.join(", ", tagovi);
        d.setTagoviTekst(tagoviTekst);
        return d;

    }




    public void dodajPregled(int id){
        dogadjajPoseta.insertogadjajPoseta(id);
        dogadjRepository.povecajBrojPoseta(id);
    }

    public void dodajLike(int id) {
        dogadjRepository.dodajLike(id);
    }

    public void dodajDislike(int id) {
        dogadjRepository.dodajDislike(id);
    }

    public List<DogadjajNajnovijiDto> getNajnoviji(){

        return dogadjRepository.getDogadjajiNajnoviji().stream().map(this::toDogadjajNajnovijiDto).collect(Collectors.toList());
    }

    private DogadjajNajnovijiDto toDogadjajNajnovijiDto(Dogadjaj dogadjaj) {
        if (dogadjaj == null) {
            return null;
        }

        DogadjajNajnovijiDto dto = new DogadjajNajnovijiDto();
        dto.setId(dogadjaj.getId());
        dto.setTitle(dogadjaj.getTitle());
        dto.setVremeKreiranja(dogadjaj.getVremeKreiranja());
        dto.setKategorija(dogadjaj.getKategorija());

        return dto;
    }

    private DogadjajNajposecenijiDto toDogadjajNajposecenijiDto(Dogadjaj dogadjaj) {
        if (dogadjaj == null) {
            return null;
        }

        DogadjajNajposecenijiDto dto = new DogadjajNajposecenijiDto();
        dto.setId(dogadjaj.getId());
        dto.setTitle(dogadjaj.getTitle());
        dto.setContent(dogadjaj.getContent());

        return dto;
    }

    public List<DogadjajNajposecenijiDto> getNajposeceniji(){
        return dogadjRepository.getDogadjajiNajposeceniji().stream().map(this::toDogadjajNajposecenijiDto).collect(Collectors.toList());
    }

    public long prijava(int id, String email,Dogadjaj dogadjaj) {
        if(dogadjaj.getMaxKapacitet()==null)
            rsvpRep.prijava(id,email);
        else{
            if(dogadjaj.getMaxKapacitet()==0){
                throw new WebApplicationException( Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Kapacitet prijava je pun"))).build());
            }else{
                rsvpRep.prijava(id,email);
                dogadjaj.setMaxKapacitet(dogadjaj.getMaxKapacitet()-1);
                dogadjRepository.updateDogadjaj(dogadjaj);
            }

        }
        long brPrijava =rsvpRep.countPrijave(id);
        return brPrijava;
    }

    public List<Dogadjaj> getMaxReakcija(){
        return dogadjRepository.getMaxReakcija();
    }

    public List<Dogadjaj> getSrodniDogadjaji(int dogadjajId){
        Dogadjaj d = dogadjRepository.findDogadjaj(dogadjajId);
        if(d==null){
            throw new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("nema dogadjaja s tim id"))).build());
        }
        return dogadjRepository.getSrodniDogadjaji(dogadjajId);
    }

}
