package br.com.sigef.model;

import br.com.sigef.enums.TipoMovimentacao;
import br.com.sigef.enums.TipoLancamento;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;

@Entity
public class MovimentacaoEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;

    private int quantidade;
    private String responsavelLancamento;

    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipo;
    
    @Enumerated(EnumType.STRING)
    private TipoLancamento tipolanc;
    
    private LocalDateTime dataHora;

    // Construtor default 
    public MovimentacaoEstoque() {
    }

    // Construtor de parametros
    public MovimentacaoEstoque(Produto produto, int quantidade, TipoMovimentacao tipo,TipoLancamento tipolanc, LocalDateTime dataHora,String responsavelLancamento) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.tipo = tipo;
        this.dataHora = dataHora;
        this.tipolanc = tipolanc;
        this.responsavelLancamento = responsavelLancamento;
    }

    public String getResponsavelLancamento() {
        return responsavelLancamento;
    }

    public void setResponsavelLancamento(String responsavelLancamento) {
        this.responsavelLancamento = responsavelLancamento;
    }
    
    public TipoLancamento getTipolanc() {
        return tipolanc;
    }

    public void setTipolanc(TipoLancamento tipolanc) {
        this.tipolanc = tipolanc;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}