package org.example.projekat.repositories.kategorija;

import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Kategorija;

import java.util.List;

public interface KategorijaRepository {
    public List<Kategorija> gelAllKategorije(int page, int size);
    public Kategorija getKategorija(String naziv);
    public Kategorija addKategorija(Kategorija kategorija);
    public void updateKategorija(Kategorija kategorija, String naziv);
    public boolean deleteKategorija(String naziv);

    public List<Dogadjaj> getDogadjajiZaKategoriju(String naziv, int page, int size);
    public long countKategorije();
    public long countDogadjajZaKategoriju(String naziv);
}
