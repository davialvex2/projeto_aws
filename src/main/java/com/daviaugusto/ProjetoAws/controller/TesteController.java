package com.daviaugusto.ProjetoAws.controller;



import com.daviaugusto.ProjetoAws.entity.Produto;
import com.daviaugusto.ProjetoAws.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produto")
public class TesteController {


    @Autowired
    private ProdutoRepository produtoRepository;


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
        return ResponseEntity.ok(produtoRepository.save(produto));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Produto> alterarProduto(@PathVariable Long id, @RequestBody Produto produto){
        Produto produto1 = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("O Produto não existe"));
        return ResponseEntity.ok(produtoRepository.save(produtoRepository.save(update(produto, produto1))));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        produtoRepository.deleteById(id);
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
