package io.github.linusmanuel.produtosapi.controller;

import io.github.linusmanuel.produtosapi.model.Produto;
import io.github.linusmanuel.produtosapi.repository.ProdutoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private static final Logger log = LoggerFactory.getLogger(ProdutoController.class);
    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        var id = UUID.randomUUID().toString();
        produto.setId(id);
        produtoRepository.save(produto);
        log.info("Produt created id={}", id);
        return produto;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> obterPorId(@PathVariable("id") String id) {
        return produtoRepository.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public void deletar(@PathVariable("id") String id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> atualizar(@PathVariable("id") String id, @RequestBody Produto produto) {
        if (!produtoRepository.existsById(id)) {feat(m2): return 404/204 on product update
            ResponseEntity.notFound().build();
        }
        produto.setId(id);
        produtoRepository.save(produto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Produto> buscar(@RequestParam("nome") String nome) {
        return produtoRepository.findByNome(nome);
    }
}
