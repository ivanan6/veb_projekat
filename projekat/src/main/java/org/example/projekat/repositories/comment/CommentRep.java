package org.example.projekat.repositories.comment;

import org.example.projekat.entities.Komentar;

import java.util.List;

public interface CommentRep {
    public List<Komentar> getComments(Integer id,int size,int pocetak);
    public Komentar addKomentar(Integer id, Komentar comment);
    public void dodajDislike(int id);
    public void dodajLike(int id);
    public Komentar getComment(int id);
    public long countComments(Integer id);
}
