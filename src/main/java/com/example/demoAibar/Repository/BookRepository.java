package com.example.demoAibar.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<com.example.demoAibar.Model.Book,Long> {
}
