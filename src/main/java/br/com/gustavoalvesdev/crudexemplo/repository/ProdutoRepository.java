package br.com.gustavoalvesdev.crudexemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gustavoalvesdev.crudexemplo.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
