[modelagem.md](https://github.com/user-attachments/files/35757827/modelagem.md)
# Documentação de Modelagem — DoaUniforme

## 1. Diagrama Entidade-Relacionamento (DER / Mermaid)

```mermaid
erDiagram
    USUARIOS ||--o{ UNIFORMES : doa
    PONTOS_COLETA ||--o{ UNIFORMES : recebe
    UNIFORMES ||--o{ SOLICITACOES : possui
    USUARIOS ||--o{ SOLICITACOES : realiza

    USUARIOS {
        bigint id PK
        varchar nome
        varchar email
        varchar senha
        varchar telefone
        varchar perfil
    }

    PONTOS_COLETA {
        bigint id PK
        varchar nome
        varchar endereco
        varchar horario_funcionamento
        varchar escola_referencia
    }

    UNIFORMES {
        bigint id PK
        varchar tipo
        varchar tamanho
        varchar escola
        varchar estado_conservacao
        varchar descricao
        varchar status
        bigint doador_id FK
        bigint ponto_coleta_id FK
    }

    SOLICITACOES {
        bigint id PK
        bigint uniforme_id FK
        bigint interessado_id FK
        varchar nome_interessado
        varchar contato_interessado
        varchar mensagem
        datetime data_solicitacao
    }
```

## 2. Diagrama de Classes de Domínio (UML)

```mermaid
classDiagram
    class Usuario {
        -Long id
        -String nome
        -String email
        -String senha
        -String telefone
        -String perfil
    }
    class PontoColeta {
        -Long id
        -String nome
        -String endereco
        -String horarioFuncionamento
        -String escolaReferencia
    }
    class Uniforme {
        -Long id
        -String tipo
        -String tamanho
        -String escola
        -String estadoConservacao
        -String descricao
        -StatusUniforme status
    }
    class Solicitacao {
        -Long id
        -String nomeInteressado
        -String contatoInteressado
        -String mensagem
        -LocalDateTime dataSolicitacao
    }
    class StatusUniforme {
        <<enumeration>>
        DISPONIVEL
        RESERVADA
        DOADA
    }

    Usuario "1" --> "0..*" Uniforme : doa
    PontoColeta "1" --> "0..*" Uniforme : armazena
    Uniforme "1" --> "0..*" Solicitacao : recebe
    Usuario "1" --> "0..*" Solicitacao : solicita
    Uniforme --> StatusUniforme
```

## 3. Casos de Uso Principais (UC01 a UC07)

* **UC01 — Cadastrar Usuário e Autenticar (RF01, RF02):** Usuário informa nome, e-mail, telefone e senha; realiza login na plataforma.
* **UC02 — Cadastrar Uniforme para Doação (RF03):** Doador preenche escola, tipo, tamanho, estado de conservação, ponto de coleta opcional e descrição.
* **UC03 — Consultar e Filtrar Uniformes (RF04, RF05):** Interessado pesquisa peças por escola, tipo, tamanho e status (`DISPONIVEL`, `RESERVADA`, `DOADA`).
* **UC04 — Solicitar Uniforme (RF06, RF09):** Interessado registra solicitação informando nome, contato e mensagem; o status da peça passa automaticamente para `RESERVADA`.
* **UC05 — Atualizar ou Excluir Uniforme (RF07, RF08, RF09):** Doador ou administrador edita informações, altera status ou remove peças indisponíveis.
* **UC06 — Gerenciar Pontos de Coleta (RF11):** Cadastro e consulta de escolas ou locais comunitários de entrega/retirada.
* **UC07 — Administrar Usuários e Peças (RF10):** Administrador visualiza e gerencia os registros da plataforma.
