package io.github.linusmanuel.produtosapi.repository;

import io.github.linusmanuel.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {}
