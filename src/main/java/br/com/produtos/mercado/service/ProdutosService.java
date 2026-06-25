package br.com.produtos.mercado.service;

import br.com.produtos.mercado.entity.Produto;
import br.com.produtos.mercado.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Service

public class ProdutosService {

    //Criar o objeto com o Autowired
    @Autowired
    private ProdutoRepository produtoRepository;

    //Listar produtos
    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    //Mostrar produto pelo ID
    public Produto findById(Long id){
        return produtoRepository.findById(id).orElse(null);
    }

    //Criar produto
    public Produto saveProduto(Produto novoProduto){
        return produtoRepository.saveAndFlush(novoProduto);
    }

    //Atualizar produto
    public Produto updateProduto(Long id, Produto produto){
        Produto produtoAtual = produtoRepository.findById(id) //Procuro e, se eu encontrar, vou guardar dentro da variável produtoAtual
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com o ID" + id)); //Resumindo essa sintaxe: caso não encontre o ID, execute uma função () que não recebe nada e que gera -> (LAMBDA) um novo erro
        produtoAtual.setNomeProduto(produto.getNomeProduto());
        //Agora, basta terminar e retornar o produto e salvar no banco de dados
        return produtoRepository.saveAndFlush(produtoAtual);
    }

        //Deletar produto
        public boolean deleteById(Long id){
            Produto produto = produtoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("O ID " + id + " não foi encontrado"));
            produtoRepository.delete(produto);
            return true;
    }
}
