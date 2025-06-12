package org.example.projekat.services;

import org.example.projekat.dto.DogadjajiDto;
import org.example.projekat.dto.DogadjajiZaKategorijuDto;
import org.example.projekat.dto.PagDogadjajiZaKategoriju;
import org.example.projekat.dto.PagKategorije;
import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Kategorija;
import org.example.projekat.greske.ErrorResponseDto;
import org.example.projekat.repositories.dogadjaj.DogadjRepository;
import org.example.projekat.repositories.kategorija.KategorijaRepository;

import javax.inject.Inject;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class KategorijaService {
    @Inject
    private KategorijaRepository kategorijaRepository;
    @Inject
    private DogadjRepository dogadjRepository;


    public PagKategorije getAllKategorije(int page, int size){
        int pocetak = (page-1)*size;
        List<Kategorija> kategorijas =kategorijaRepository.gelAllKategorije(size,pocetak);
        PagKategorije pag = new PagKategorije();
        pag.setUkupno(kategorijaRepository.countKategorije());
        pag.setKategorije(kategorijas);
        return  pag;
    }
    public Kategorija getKategorija(String naziv){
        return kategorijaRepository.getKategorija(naziv);
    }
    public Kategorija addKategorija(Kategorija kategorija){
        Kategorija kategorija1 = kategorijaRepository.getKategorija(kategorija.getNazivKategorije());
        if(kategorija1!=null){
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ime kategorije vec postoji"))).build()
            );
        }
        return kategorijaRepository.addKategorija(kategorija);

    }

    public void updateKategorija(Kategorija kategorija, String naziv){
        Kategorija kategorija1 = kategorijaRepository.getKategorija(kategorija.getNazivKategorije());
        if(kategorija1!=null){
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ime kategorije vec postoji"))).build()
            );
        }
        kategorijaRepository.updateKategorija(kategorija,naziv);
    }

    public boolean deleteKategorija(String naziv){
        int broj = dogadjRepository.brojDogadjajaZaKAtegoriju(naziv);
        if(broj == 0){
            kategorijaRepository.deleteKategorija(naziv);
            return true;
        } else if (broj ==-1) {
            throw new WebApplicationException(
                    Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Doslo je od greske prilikom brojanja dogadjaja"))).build()
            );
        }else {
            return false;
        }




    }

    public PagDogadjajiZaKategoriju getDogadjajiZaKategoriju(String naziv, int page, int size){
        Kategorija kategorija = getKategorija(naziv);
        if(kategorija==null){
            throw new WebApplicationException(Response.status(400).entity(new ErrorResponseDto(Arrays.asList("Ne postoji kategorija"))).build());
        }
        int pocetak = (page-1)*size;
        long ukupno = kategorijaRepository.countDogadjajZaKategoriju(naziv);
        PagDogadjajiZaKategoriju pag = new PagDogadjajiZaKategoriju();
        pag.setUkupno(ukupno);
        List<DogadjajiZaKategorijuDto> lista =  kategorijaRepository.getDogadjajiZaKategoriju(naziv,size,pocetak).stream().map(this::toDto).collect(Collectors.toList());
        pag.setDogadjaji(lista);
        return pag;

    }

    private DogadjajiZaKategorijuDto toDto(Dogadjaj dogadjaj){
        DogadjajiZaKategorijuDto d = new DogadjajiZaKategorijuDto();
        d.setId(dogadjaj.getId());
        d.setTitle(dogadjaj.getTitle());
        d.setContent(dogadjaj.getContent());
        d.setVremeKreiranja(dogadjaj.getVremeKreiranja());
        return d;
    }

    public long countKategorije() {
        return kategorijaRepository.countKategorije();
    }

}
