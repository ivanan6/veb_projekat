package org.example.projekat.repositories.rsvp;

public interface RsvpRep {
    public void prijava(int id, String email);
    public long countPrijave(int id);
}
