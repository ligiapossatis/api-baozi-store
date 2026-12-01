package com.baozistore.api_baozi_store.repository;

import com.baozistore.api_baozi_store.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
}
