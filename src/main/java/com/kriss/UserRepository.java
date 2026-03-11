package com.kriss;

public class UserRepository {

    public String findUser(int id) {
        // In a real application, this would query a database
        if (id == 1) {
            return "Alice";
        } else if (id == 2) {
            return "Bob";
        } else {
            return "Unknown User";
        }
    }
}
