package com.example.carteiro.Service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.carteiro.DTO.CartaDTO;
import com.example.carteiro.DTO.CartaResponseDTO;
import com.example.carteiro.Entity.Carta;
import com.example.carteiro.Repository.CartaRepository;

@Service
public class CartaService {
  private CartaRepository repository;

  public CartaService(CartaRepository repository) {
    this.repository = repository;
  }

  public CartaResponseDTO salvarCarta(CartaDTO dto){
    Carta carta = new Carta(dto.titulo(), dto.texto(), dto.numeroPaginas());
    Carta salvo = repository.save(carta);
    return new CartaResponseDTO(salvo.getId(), salvo.getTitulo(), 
    salvo.getTexto(), salvo.getNumeroPaginas());
  }

  public List<CartaResponseDTO> listaCartas(){
    
    return repository.findAll().stream()
    .map(cart -> new CartaResponseDTO(cart.getId(), cart.getTexto(), cart.getTitulo(),
     cart.getNumeroPaginas())).toList();
  }

  public CartaResponseDTO atualizar(Long id, CartaDTO dto){

    Carta carta = repository.findById(id).orElseThrow(() -> new RuntimeException
    ("Não encontrado"));

    carta.setTitulo(dto.titulo());
    carta.setTexto(dto.texto());
    carta.setNumeroPaginas(dto.numeroPaginas());

    Carta atualizado = repository.save(carta);

    return new CartaResponseDTO(atualizado.getId(), atualizado.getTitulo(), 
    atualizado.getTexto(), atualizado.getNumeroPaginas());   

  }

  public CartaResponseDTO delete(Long id){
    if (!repository.existsById(id)) {
        throw new RuntimeException("Não encontrado");
    }
    repository.deleteById(id);
    return new CartaResponseDTO();
  }


}
