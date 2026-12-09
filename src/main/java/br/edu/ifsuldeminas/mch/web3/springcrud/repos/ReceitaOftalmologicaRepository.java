package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.ReceitaOftalmologica;

@Repository
public interface ReceitaOftalmologicaRepository extends JpaRepository<ReceitaOftalmologica, Integer> {
}
