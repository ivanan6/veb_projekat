package org.example.projekat.services;

import org.example.projekat.repositories.rsvp.RsvpRep;

import javax.inject.Inject;

public class RsvpService {
    @Inject
    private RsvpRep rsvpRep;

    public long brojPrijava(int id){
        return rsvpRep.countPrijave(id);
    }
}
