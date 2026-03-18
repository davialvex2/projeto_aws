package com.daviaugusto.ProjetoAws.controller;



import com.daviaugusto.ProjetoAws.enums.EventType;
import com.daviaugusto.ProjetoAws.entity.Produto;
import com.daviaugusto.ProjetoAws.repository.ProdutoRepository;
import com.daviaugusto.ProjetoAws.service.ProductPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/produto")
public class TesteController {


    private ProdutoRepository produtoRepository;

    private ProductPublisher productPublisher;

    @Autowired
    public TesteController(ProdutoRepository produtoRepository, ProductPublisher productPublisher){
        this.produtoRepository = produtoRepository;
        this.productPublisher = productPublisher;
    }


    @GetMapping
    public ResponseEntity<Iterable<Produto>> listaProdutos(){
        return ResponseEntity.ok(produtoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProduto(@PathVariable Long id){
        return ResponseEntity.ok(produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("O Produto não existe")));
    }


    @PostMapping
    public ResponseEntity<Produto> salvarProduto(@RequestBody Produto produto){
        Produto produtoCriado = produtoRepository.save(produto);

        productPublisher.publishProductEvent(produtoCriado, EventType.PRODUCT_CREATED, "Davi");
        return ResponseEntity.ok(produtoCriado);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Produto> alterarProduto(@PathVariable Long id, @RequestBody Produto produto){
        Produto produto1 = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("O Produto não existe"));
        Produto produtoAlterado = produtoRepository.save(update(produto, produto1));

        productPublisher.publishProductEvent(produtoAlterado, EventType.PRODUCT_UPDATE, "Suzy");
        return ResponseEntity.ok(produtoAlterado);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
         Optional<Produto> produto = produtoRepository.findById(id);
         Produto produtoExcluido = produto.get();
         productPublisher.publishProductEvent(produtoExcluido, EventType.PRODUCT_DELETE, "Daniel");

         produtoRepository.delete(produtoExcluido);


        return ResponseEntity.ok().build();
    }


    public Produto update(Produto produtoNovo, Produto produtoVelho){

        produtoVelho.setCodigo(produtoNovo.getCodigo() != null ? produtoNovo.getCodigo() : produtoVelho.getCodigo());
        produtoVelho.setId(produtoNovo.getId() != null ? produtoNovo.getId() : produtoVelho.getId());
        produtoVelho.setNome(produtoNovo.getNome() != null ? produtoNovo.getNome() : produtoVelho.getNome());
        produtoVelho.setModelo(produtoNovo.getModelo() != null ? produtoNovo.getModelo() : produtoVelho.getModelo());
        produtoVelho.setPreco(produtoNovo.getPreco() != null ? produtoNovo.getPreco() : produtoVelho.getPreco());

        return produtoVelho;
    }





}
