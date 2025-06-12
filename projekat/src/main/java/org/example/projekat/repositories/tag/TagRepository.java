package org.example.projekat.repositories.tag;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Tag;

import java.util.List;

public interface TagRepository {
    public Tag createTag(Tag tag);
    public Tag getTag(String naziv);
    public List<String> getNazivTagovi(List<Integer> ids);
}
