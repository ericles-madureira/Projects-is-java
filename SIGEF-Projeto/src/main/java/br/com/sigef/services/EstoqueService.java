package br.com.sigef.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.com.sigef.enums.TipoLancamento;
import br.com.sigef.enums.TipoMovimentacao;
import br.com.sigef.model.MovimentacaoEstoque;
import br.com.sigef.model.Produto;
import br.com.sigef.repository.MovimentacaoEstoqueRepository;
import br.com.sigef.repository.ProdutoRepository;
import jakarta.transaction.Transactional;

@Service
public class EstoqueService {
    private final ProdutoRepository produtoRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;

    public EstoqueService(ProdutoRepository produtoRepository, MovimentacaoEstoqueRepository movimentacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public MovimentacaoEstoque registrarMovimentacao(Long produtoId, int quantidade, TipoLancamento tipolanc,
            TipoMovimentacao tipo) {
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        if (tipolanc == TipoLancamento.ENTRADA) {
            produto.setQuantidade(produto.getQuantidade() + quantidade);
        } else if (tipolanc == TipoLancamento.SAIDA) {
            if (produto.getQuantidade() < quantidade) {
                throw new RuntimeException("Estoque insuficiente.");
            }
            produto.setQuantidade(produto.getQuantidade() - quantidade);
        }

        produtoRepository.save(produto);

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
        movimentacao.setProduto(produto);
        movimentacao.setQuantidade(quantidade);
        movimentacao.setTipolanc(tipolanc); // Grava a regra matemática
        movimentacao.setTipo(tipo); // Grava a regra contábil
        movimentacao.setDataHora(LocalDateTime.now());

        return movimentacaoRepository.save(movimentacao);
    }
}
