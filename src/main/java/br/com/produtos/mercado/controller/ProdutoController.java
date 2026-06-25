package br.com.produtos.mercado.controller;

import br.com.produtos.mercado.entity.Produto;
import br.com.produtos.mercado.service.ProdutosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    //Se no service, precisei injetar a dependência do Repository, aqui, preciso injetar a dependência do service.
    @Autowired
    private ProdutosService  produtosService;

    //Após os primeiros testes, verifiquei que quando eu tentava atualizar ou deletar um produto inexistente, ele quebrava minha exceção, de fato.
    //A mensagem, porém, aparecia somente no terminal do POSTMAN.
    //Vou criar um tratamento de erros
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> tratarErros(RuntimeException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @GetMapping("/listar")
   public ResponseEntity<List<Produto>> findAll(){
       List<Produto> produtos = produtosService.findAll();
       return ResponseEntity.ok().body(produtos);
   }

    //Buscar pelo ID
    @GetMapping("/listar/{id}")
    public ResponseEntity<Produto> findById(@PathVariable Long id){ //Dentro do ResponseEntity, passo o nome da entidade
       Produto produto = produtosService.findById(id);
       return ResponseEntity.ok().body(produto);
    }

    //Criar novo produto
    @PostMapping("/criar")
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produtoInserido){
        Produto produto = produtosService.saveProduto(produtoInserido);
        return ResponseEntity.ok().body(produto);
    }

    //Atualizar produto
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produtoAtualizado){
        Produto produto = produtosService.updateProduto(id,produtoAtualizado);
        return ResponseEntity.ok().body(produto);

    }

    //Deletar produto
    @DeleteMapping("/apagar/{id}")
    public ResponseEntity<Boolean> deletar(@PathVariable Long id){
        boolean flag = produtosService.deleteById(id);
        return ResponseEntity.ok().body(flag);

    }
}
