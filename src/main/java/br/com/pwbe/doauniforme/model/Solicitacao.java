package br.com.pwbe.doauniforme.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "solicitacoes")
public class Solicitacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "uniforme_id")
    private Uniforme uniforme;

    @ManyToOne
    @JoinColumn(name = "interessado_id")
    private Usuario interessado;

    private String nomeInteressado;

    private String contatoInteressado;

    @Column(length = 400)
    private String mensagem;

    private LocalDateTime dataSolicitacao = LocalDateTime.now();

    public Solicitacao() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Uniforme getUniforme() { return uniforme; }
    public void setUniforme(Uniforme uniforme) { this.uniforme = uniforme; }
    public Usuario getInteressado() { return interessado; }
    public void setInteressado(Usuario interessado) { this.interessado = interessado; }
    public String getNomeInteressado() { return nomeInteressado; }
    public void setNomeInteressado(String nomeInteressado) { this.nomeInteressado = nomeInteressado; }
    public String getContatoInteressado() { return contatoInteressado; }
    public void setContatoInteressado(String contatoInteressado) { this.contatoInteressado = contatoInteressado; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public LocalDateTime getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDateTime dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }
}
