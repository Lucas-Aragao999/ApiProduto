package br.com.bentao.ApiProduto.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.bentao.ApiProduto.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    List<Produto> findByNome(String nome);
    List<Produto> findByNomeContaining (String parteDoNome); 
}
