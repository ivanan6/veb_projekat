package org.example.projekat.repositories.dogadja_tag;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.DogadjajTag;
import org.example.projekat.entities.Tag;

import java.util.List;

public interface DogadjajTagRepository {
    public void createTagDogadjaj(int dogadjaj_id, int tag_id);
    public List<Integer> findTagsForDogadjaj(int n);
    public void obrisiTagoveDogadjaja(int id);
    public List<Integer> getDogadjajiFromTag(int id);
}
