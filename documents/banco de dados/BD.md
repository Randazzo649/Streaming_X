# Levantamento do BD para Streaming Web

## Usuarios

| Coluna        | Tipo de dado |
| ------------- | ------------ |
| id (PK)       | INT          |
| nome          | VARCHAR(50)  |
| email         | VARCHAR(150) |
| senha         | VARCHAR(255) |
| data_cadastro | DATETIME     |
| admin         | BOOLEAN      |

## Perfis

| Coluna          | Tipo de dado |
| --------------- | ------------ |
| id_perfil (PK)  | INT          |
| id_usuario (FK) | INT          |
| nome_perfil     | VARCHAR(50)  |
| foto            | VARCHAR(100) |

> **foto:** caminho do arquivo na pasta dentro do servidor.

## Filmes

| Coluna        | Tipo de dado |
| ------------- | ------------ |
| id (PK)       | INT          |
| nome          | VARCHAR(100) |
| descricao     | VARCHAR(500) |
| arquivo_filme | VARCHAR(100) |
| genero        | VARCHAR(20)  |
| nota          | INT          |
| ano           | INT          |
| diretor       | VARCHAR(50)  |
| atores        | VARCHAR(50)  |
| duracao       | INT          |

> **arquivo_filme:** caminho do arquivo na pasta dentro do servidor.
> **duracao:** em segundos.

## Serie

| Coluna    | Tipo de dado |
| --------- | ------------ |
| id (PK)   | INT          |
| nome      | VARCHAR(100) |
| descricao | VARCHAR(500) |
| genero    | VARCHAR(20)  |
| nota      | INT          |
| ano       | INT          |
| diretor   | VARCHAR(50)  |
| atores    | VARCHAR(50)  |

## Temporada

| Coluna        | Tipo de dado |
| ------------- | ------------ |
| id (PK)       | INT          |
| id_serie (FK) | INT          |
| nome          | VARCHAR(100) |

## Episodio

| Coluna            | Tipo de dado |
| ----------------- | ------------ |
| id (PK)           | INT          |
| id_temporada (FK) | INT          |
| nome              | VARCHAR(100) |
| arquivo_episodio  | VARCHAR(100) |
| numero            | INT          |
| duracao           | INT          |

> **arquivo_episodio:** caminho do arquivo na pasta dentro do servidor.
> **duracao:** em segundos.

## Favoritos

| Coluna         | Tipo de dado |
| -------------- | ------------ |
| id (PK)        | INT          |
| id_perfil (FK) | INT          |
| id_filme (FK)  | INT          |
| id_serie (FK)  | INT          |
| data_favorito  | DATETIME     |

## Assistidos

| Coluna              | Tipo de dado |
| ------------------- | ------------ |
| id (PK)             | INT          |
| id_perfil (FK)      | INT          |
| id_filme (FK)       | INT          |
| id_episodio (FK)    | INT          |
| progresso           | INT          |
| concluido           | BOOLEAN      |
| data_inicio         | DATETIME     |
| ultima_visualizacao | DATETIME     |

## Desenvolvido Por

- Henrique