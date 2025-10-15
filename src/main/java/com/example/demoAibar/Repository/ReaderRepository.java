package com.example.demoAibar.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReaderRepository extends JpaRepository<com.example.demoAibar.Model.Reader,Long> {

}
