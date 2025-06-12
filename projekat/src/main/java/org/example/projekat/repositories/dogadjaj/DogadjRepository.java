package org.example.projekat.repositories.dogadjaj;

import org.example.projekat.entities.Dogadjaj;

import java.util.List;

public interface DogadjRepository {
    public int brojDogadjajaZaKAtegoriju(String naziv);
    public List<Dogadjaj> getDogadjaji(int page, int limit);
    public Dogadjaj createDogadjaj(Dogadjaj dogadjaj);
    public Dogadjaj findDogadjaj(int id);
    public Dogadjaj updateDogadjaj(Dogadjaj dogadjaj);
    public void deleteDogadjaj(int id);
    public List<Dogadjaj> findDogadjaji(String query,int page, int limit);
    public void povecajBrojPoseta(int id);
    public List<Dogadjaj> getDogadjajiNajposeceniji();
    public List<Dogadjaj> getDogadjajiNajnoviji();
    public void dodajDislike(int id);
    public void dodajLike(int id);
    public List<Dogadjaj> getMaxReakcija();
    public List<Dogadjaj> getDogadjajiZaTag(List<Integer> ids);
    public List<Dogadjaj> getSrodniDogadjaji(int dogadjajId);
    public long countDogadjajSearch(String kveri);
    public long countDogadjaj();


}
