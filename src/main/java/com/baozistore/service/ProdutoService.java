package com.baozistore.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baozistore.dto.ProdutoAtualizacaoRequest;
import com.baozistore.dto.ProdutoRequest;
import com.baozistore.dto.ProdutoResponse;
import com.baozistore.exception.ConflitoException;
import com.baozistore.exception.RecursoNaoEncontradoException;
import com.baozistore.model.Produto;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;

    public ProdutoService(ProdutoRepository produtoRepository, PedidoRepository pedidoRepository) {
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional
    public ProdutoResponse criar(ProdutoRequest request) {
        // Somente true explícito torna o produto disponível
        boolean disponivel = Boolean.TRUE.equals(request.estoque());
        Produto produto = new Produto(request.nome(), request.preco(), disponivel);
        return ProdutoResponse.de(produtoRepository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar() {
        return produtoRepository.findAll().stream().map(ProdutoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponse buscarPorId(Long id) {
        return ProdutoResponse.de(obter(id));
    }

    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoAtualizacaoRequest request) {
        Produto produto = obter(id);
        produto.atualizar(request.nome(), request.preco(), request.estoque());
        return ProdutoResponse.de(produto);
    }

    @Transactional
    public void excluir(Long id) {
        Produto produto = obter(id);
        if (pedidoRepository.existsByProdutoId(id)) {
            throw new ConflitoException("Produto com id " + id + " possui pedidos associados e não pode ser excluído.");
        }
        produtoRepository.delete(produto);
    }

    private Produto obter(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com id " + id + " não encontrado."));
    }
}
