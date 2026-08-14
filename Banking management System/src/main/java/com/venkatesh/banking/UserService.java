package com.venkatesh.banking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    // ================= REGISTER =================

    public void register(User user) {

        repo.save(user);
    }

    // ================= LOGIN =================

    public boolean login(String email, String password) {

        User user = repo.findByEmail(email);

        if(user != null && user.getPassword().equals(password)) {

            return true;
        }

        return false;
    }

    // ================= GET USER =================

    public User getUserByEmail(String email){

        return repo.findByEmail(email);
    }
}