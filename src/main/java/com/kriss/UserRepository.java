package com.kriss;


import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends org.springframework.data.repository.Repository<User, Integer> {
    Optional<User> findById(long id);
}