package br.com.pwbe.doauniforme.model;

public enum StatusUniforme {
    DISPONIVEL("Disponível"),
    RESERVADA("Reservada"),
    DOADA("Doada");

    private final String descricao;

    StatusUniforme(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
