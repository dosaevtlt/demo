package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "select * from users where email = :email", nativeQuery = true)
    //User findByEmail(@Param(value = "email") String emailP);
    //т.к. параметр совпадает по имени с параметром в запросе @Param указывать не нужно
    Optional<User> findByEmail(String email);

    //JPQL. 2 способ
//    @Query(value = "select u from User u where u.email = :email")
//    User findByEmail(String email);

    //JPA. spring jpa specification. 3 способ
//    @Query("select u from User u where u.email = ?1 and u.age > ?2")
//    List<User> findByEmailAndAgeAfter(String email, Integer age);
}
