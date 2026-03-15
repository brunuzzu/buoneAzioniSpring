package com.gooddeeds.demo.user;

import org.springframework.stereotype.Service;

@Service
public class AppUserService {
    private final AppUserRepository appUserRepository;

    public AppUserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public Iterable<AppUser> getAllUsers() {
        return appUserRepository.findAll();
    }

    public AppUser getUserByUsername(String username) {
        return appUserRepository.findByUsername(username).orElse(null);
    }

    public AppUser getUserById(Long id) {
        return appUserRepository.findById(id).orElse(null);
    }

    public AppUser createUser(AppUser user) {
        return appUserRepository.save(user);
    }

    public AppUser updateUser(Long id, AppUser user) {
        if (appUserRepository.existsById(id)) {
            user.setId(id);
            return appUserRepository.save(user);
        }
        return null;
    }

    public void deleteUser(Long id) {
        appUserRepository.deleteById(id);
    }
}