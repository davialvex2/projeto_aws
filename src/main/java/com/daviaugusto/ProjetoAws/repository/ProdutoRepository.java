package com.daviaugusto.ProjetoAws.repository;


import com.daviaugusto.ProjetoAws.entity.Produto;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ProdutoRepository extends CrudRepository<Produto, Long> {

    Optional<Produto> findByCodigo(String codigo);

}
