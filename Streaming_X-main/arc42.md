````# Projeto Streaming Web

## 1. Introdução e Metas

O sistema tem como objetivo ser uma plataforma de streaming contendo filmes e series, para usuarios de diversas faixas etarias e generos além de estudios e produtoras que desejam colocar suas obras no site. As principais funcionalidades do sistema são:

    
Cadastro e Login de Usuarios
Criação, alteração e utilização de perfis dentro do usuario
Adição de obras no catalogo

## 2. Restrições de arquitetura


# 3 - CONTEXTO E ESCOPO
O sistema tem como objetivo disponibilizar uma plataforma gratuita para visualização e consumo de filmes e séries. A plataforma permite que os usuários naveguem pelo catálogo de obras cinematográficas, assistam aos conteúdos disponíveis, realizem avaliações e façam downloads. Além disso, o sistema disponibiliza funcionalidades administrativas que permitem o gerenciamento do catálogo, possibilitando a inclusão e a remoção de filmes e séries.

# 3.1 - CONTEXTO DE NEGÓCIO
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



# 3.2 - CONTEXTO TÉCNICO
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