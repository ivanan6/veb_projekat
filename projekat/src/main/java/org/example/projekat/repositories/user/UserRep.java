package org.example.projekat.repositories.user;

import org.example.projekat.entities.User;

import java.util.List;

public interface UserRep {
    public User getUser(String email);
    public User addUser(User user);
    public List<User> getAllUsers(int size, int pocetak);
    public void updateUser(User user);
    public boolean promeniStatus(int id, boolean status);
    public long counUsers();
}
