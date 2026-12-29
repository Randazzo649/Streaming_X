# Projeto Streaming Web

## Desenvolvido Por

- Lucas
- Fernanda

## 1. Introdução e Metas

O sistema tem como objetivo ser uma plataforma de streaming contendo filmes e series para usuarios de diversas faixas etarias e generos além de Administradores que podem colocar obras no site. As principais funcionalidades do sistema são:
    
    - Cadastro e Login de Usuarios
    - Criação, alteração e utilização de perfis dentro do usuario
    - Adição, alteração e exclusão de obras no catalogo
    - Adição, alteração e exclusão de informações sobre a obra, temporada e episodios
    - Consulta do catalogo de obras através dos perfis 
    - Recomendações de obras através das preferencias do perfil
    - Possibilitar o perfil de acessar e ver as obras

### 1.1 Visão Geral das Regras e Restrições

Os Principais Requisitos são:

    - As ações e funcionalidades do Usuario e Perfil
    - O gerenciamento de conteudos pelo Administrador
    - A adaptação de recomendações com base em preferencias do perfil

### 1.2 Metas de Qualidade

As metas de qualidade do sistema são:

    - Segurança, proteger os dados e informações do usuario
    - Performance, garantiar que o sistema funcione de forma constante
    - Manutenibilidade, facilitar a evolução e alteração do sistema futuramente
    - Usabilidade, possibilitar que qualquer faixa etaria possa utilizar o sistema com facilidade
    - Escabilidade, assegurar que o sistema funcione com o aumento de numero de usuarios e informações

### 1.3 Stakeholders

Os principais stakeholders da plataforma são os usuarios consumidores de obras como filmes e series além de administradores.


## 3 - Contexto e Escopo
O sistema tem como objetivo disponibilizar uma plataforma gratuita para visualização e consumo de filmes e séries. A plataforma permite que os usuários naveguem pelo catálogo de obras cinematográficas, assistam aos conteúdos disponíveis, realizem avaliações e façam downloads. Além disso, o sistema disponibiliza funcionalidades administrativas que permitem o gerenciamento do catálogo, possibilitando a inclusão e a remoção de filmes e séries.

### 3.1 - Contexto de Negócio
Usuários => usa o sistema para avaliar, assistir, baixar e visualizar filmes e séries de forma gratuita. 
Administrador => responsável por adicionar e remover filmes e séries da plataforma

```mermaid
flowchart LR
    U["Usuário"]
    A["Administrador"]

    S(["Plataforma de Filmes e Séries"])

    U -->|"Visualizar catálogo"| S
    U -->|"Assistir filmes e séries"| S
    U -->|"Avaliar obras"| S
    U -->|"Baixar conteúdos autorizados"| S

    A -->|"Adicionar filmes e séries"| S
    A -->|"Remover filmes e séries"| S
    A -->|"Gerenciar catálogo"| S
```



### 3.2 - Contexto Técnico
O sistema utiliza HTML, CSS e JavaScript no frontend, Java no backend e MySQL para armazenamento dos dados. A tecnologia de armazenamento dos vídeos ainda será definida.

```mermaid
flowchart TB
    U["Usuário"]
    ADM["Administrador"]

    subgraph SISTEMA["Sistema de Filmes e Séries"]
        WEB["Frontend<br/>HTML + CSS + JavaScript"]
        API["Backend<br/>Java"]
        DB[("Banco de Dados<br/>MySQL")]
        MEDIA["Armazenamento de Vídeos<br/>A definir"]

        WEB <-->|"Requisições HTTP"| API
        API <-->|"Consultas SQL / JDBC"| DB
        API -.->|"Acesso aos arquivos"| MEDIA
    end

    U --> WEB
    ADM --> WEB
```