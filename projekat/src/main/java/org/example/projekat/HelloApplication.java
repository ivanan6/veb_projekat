package org.example.projekat;


import org.example.projekat.repositories.comment.CommentRep;
import org.example.projekat.repositories.comment.CommentRepImpl;
import org.example.projekat.repositories.dogadja_tag.DogadjajTagRepository;
import org.example.projekat.repositories.dogadja_tag.DogadjajTagRepositoryImpl;
import org.example.projekat.repositories.dogadjaj.DogadjRepository;
import org.example.projekat.repositories.dogadjaj.DogadjajRepositoryImpl;
import org.example.projekat.repositories.dogadjaj_poseta.DogadjajPoseta;
import org.example.projekat.repositories.dogadjaj_poseta.DogadjajPosetaImpl;
import org.example.projekat.repositories.kategorija.KategorijaRepository;
import org.example.projekat.repositories.kategorija.KategorijaRepositoryImpl;
import org.example.projekat.repositories.rsvp.RsvpImpl;
import org.example.projekat.repositories.rsvp.RsvpRep;
import org.example.projekat.repositories.tag.TagRepository;
import org.example.projekat.repositories.tag.TagRepositoryImpl;
import org.example.projekat.repositories.user.UserRep;
import org.example.projekat.repositories.user.UserRepImpl;
import org.example.projekat.services.*;
//import org.example.projekat.services.DogadjajService;
//import org.example.projekat.start.StartService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

import javax.inject.Singleton;
import javax.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class HelloApplication extends ResourceConfig {
    public HelloApplication() {
        property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE,true);

        AbstractBinder binder = new AbstractBinder() {
            @Override
            protected void configure() {
                this.bind(DogadjajRepositoryImpl.class).to(DogadjRepository.class).in(Singleton.class);
                this.bind(CommentRepImpl.class).to(CommentRep.class).in(Singleton.class);
                this.bind(UserRepImpl.class).to(UserRep.class).in(Singleton.class);
                this.bind(KategorijaRepositoryImpl.class).to(KategorijaRepository.class).in(Singleton.class);
                this.bind(TagRepositoryImpl.class).to(TagRepository.class).in(Singleton.class);
                this.bind(DogadjajTagRepositoryImpl.class).to(DogadjajTagRepository.class).in(Singleton.class);
                this.bind(DogadjajPosetaImpl.class).to(DogadjajPoseta.class).in(Singleton.class);
                this.bind(RsvpImpl.class).to(RsvpRep.class).in(Singleton.class);
                //this.bindAsContract(DogadjajService.class);
                this.bindAsContract(CommentService.class);
                this.bindAsContract(UserService.class).in(Singleton.class);
                this.bindAsContract(KategorijaService.class);
                this.bindAsContract(DogadjajService.class);
                this.bindAsContract(TagService.class);
                this.bindAsContract(RsvpService.class);
                //this.bindAsContract(DogadjajService.class);

            }
        };

        register(binder);
        register(org.glassfish.jersey.server.validation.ValidationFeature.class);

        packages("org.example.projekat");
    }

}