package br.com.lima.cadastroprodutos.controller;

import br.com.lima.cadastroprodutos.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private static final List<Produto> produtos = new ArrayList<>();

    static {
        produtos.add(new Produto(1, "Notebook", 4500.0));
        produtos.add(new Produto(2, "Mouse", 120.0));
        produtos.add(new Produto(3, "Teclado", 300.0));
    }

    @GetMapping
    public List<Produto> listar() {
        return produtos;
    }

    @GetMapping("/{id}")
    public Produto buscar(@PathVariable Integer id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        produtos.add(produto);
        return produto;
    }

    @PatchMapping("/{id}")
    public Produto atualizar(@PathVariable Integer id,
                             @RequestBody Produto produtoAtualizado) {

        Produto produto = buscar(id);

        if (produto != null) {
            produto.setNome(produtoAtualizado.getNome());
            produto.setPreco(produtoAtualizado.getPreco());
        }

        return produto;
    }

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Integer id) {
        produtos.removeIf(p -> p.getId().equals(id));
        return "Produto removido com sucesso!";
    }
}