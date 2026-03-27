package br.com.josepetruciodev.spring_boot_essentials.service;

import br.com.josepetruciodev.spring_boot_essentials.database.model.ProdutoEntity;
import br.com.josepetruciodev.spring_boot_essentials.dtos.ProdutoDto;
import br.com.josepetruciodev.spring_boot_essentials.exception.NotFoundException;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ProdutoService {

    private static final List<ProdutoEntity> PRODUTOS = new ArrayList<>();

    static{

            PRODUTOS.add(ProdutoEntity.builder()
                    .id(1)
                    .nome("notebook")
                    .preco(new BigDecimal(5000))
                    .quantidade(10)
                    .build());
            PRODUTOS.add(ProdutoEntity.builder()
                    .id(2)
                    .nome("iphone")
                    .preco(new BigDecimal(7000))
                    .quantidade(10)
                    .build());
            PRODUTOS.add(ProdutoEntity.builder()
                    .id(3)
                    .nome("mouse")
                    .preco(new BigDecimal(100))
                    .quantidade(10)
                    .build());

    }

    public List<ProdutoEntity> findAll() {
        return new ArrayList<>(PRODUTOS);
    }

    public ProdutoEntity criarProduto(ProdutoDto produtoDto) {
        Integer identificador = PRODUTOS.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoProduto = ProdutoEntity.builder()
                .id(identificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

        PRODUTOS.add(novoProduto);
        return novoProduto;
    }

    public ProdutoEntity atualizarProduto(ProdutoDto produtoDto, Integer id) throws NotFoundException {
        ProdutoEntity produto = PRODUTOS.stream()
                .filter(p -> p.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        produto.setNome(produtoDto.getNome());
        produto.setPreco(produtoDto.getPreco());
        produto.setQuantidade(produtoDto.getQuantidade());
        return produto;
    }

    public void removerProduto(Integer id){
        PRODUTOS.removeIf(p -> p.getId().equals(id));
    }

}
