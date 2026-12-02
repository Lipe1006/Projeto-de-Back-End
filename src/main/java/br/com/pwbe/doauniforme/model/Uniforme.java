package br.com.pwbe.doauniforme.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "uniformes")
public class Uniforme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O tipo da peça é obrigatório")
    @Column(nullable = false)
    private String tipo; // Camiseta, Calça, Agasalho, Bermuda, etc.

    @NotBlank(message = "O tamanho é obrigatório")
    @Column(nullable = false)
    private String tamanho; // P, M, G, GG, 10, 12, 14, etc.

    @NotBlank(message = "A escola é obrigatória")
    @Column(nullable = false)
    private String escola;

    @NotBlank(message = "O estado de conservação é obrigatório")
    @Column(nullable = false)
    private String estadoConservacao; // Novo, Seminovo, Bom estado

    @Column(length = 500)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusUniforme status = StatusUniforme.DISPONIVEL;

    @ManyToOne
    @JoinColumn(name = "doador_id")
    private Usuario doador;

    @ManyToOne
    @JoinColumn(name = "ponto_coleta_id")
    private PontoColeta pontoColeta;

    public Uniforme() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }
    public String getEscola() { return escola; }
    public void setEscola(String escola) { this.escola = escola; }
    public String getEstadoConservacao() { return estadoConservacao; }
    public void setEstadoConservacao(String estadoConservacao) { this.estadoConservacao = estadoConservacao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public StatusUniforme getStatus() { return status; }
    public void setStatus(StatusUniforme status) { this.status = status; }
    public Usuario getDoador() { return doador; }
    public void setDoador(Usuario doador) { this.doador = doador; }
    public PontoColeta getPontoColeta() { return pontoColeta; }
    public void setPontoColeta(PontoColeta pontoColeta) { this.pontoColeta = pontoColeta; }
}
