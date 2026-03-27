package br.com.josepetruciodev.spring_boot_essentials.controller;

import br.com.josepetruciodev.spring_boot_essentials.database.model.ProdutoEntity;
import br.com.josepetruciodev.spring_boot_essentials.dtos.ProdutoDto;
import br.com.josepetruciodev.spring_boot_essentials.exception.NotFoundException;
import br.com.josepetruciodev.spring_boot_essentials.service.ProdutoService;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor //substitui a criação de construtores do private final e menos restrito de usar que o autowired
public class ProdutoController {

    private final ProdutoService produtoService; //Necessario ser um Bean par ser injetada.


    //retorna a lista de produtos mockada para teste, sem uso do banco de dados inicialmente
    @GetMapping//(produces = MediaType.APPLICATION_JSON_VALUE) para mudar o retorno com a classe MediaType
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoEntity> findAll() {
        return produtoService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity criarProduto(@RequestBody ProdutoDto produtoDto) {
        return produtoService.criarProduto(produtoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutoEntity atualizarProduct(@PathVariable Integer id,
                                          @RequestBody ProdutoDto produtoDto) throws NotFoundException {
        return produtoService.atualizarProduto(produtoDto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirProduto(@PathVariable Integer id) {
        produtoService.removerProduto(id);
    }

}
