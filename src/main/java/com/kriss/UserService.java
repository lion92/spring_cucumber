package com.kriss;

public class UserService {

    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getUserName(int id) {
        return repository.findById(id)
                .map(User::getName)
                .orElse("Unknown User");
    }
}
