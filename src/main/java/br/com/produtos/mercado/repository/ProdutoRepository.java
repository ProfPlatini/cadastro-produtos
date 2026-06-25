package br.com.produtos.mercado.repository;

import br.com.produtos.mercado.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto,Long > {
}
