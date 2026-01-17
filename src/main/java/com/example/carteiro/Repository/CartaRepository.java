package com.example.carteiro.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.carteiro.Entity.Carta;

@Repository
public interface CartaRepository extends JpaRepository<Carta , Long>{

}
