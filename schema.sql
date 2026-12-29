CREATE DATABASE streaming;
USE streaming;

CREATE TABLE usuarios (
	id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(150) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    data_cadastro DATETIME,
    is_admin BOOLEAN
);

CREATE TABLE perfis (
	id INT AUTO_INCREMENT PRIMARY KEY,
	id_usuario INT,
    nome_perfil VARCHAR(50) NOT NULL,
    foto VARCHAR(100) NOT NULL,
    CONSTRAINT fk_usuario
		FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);

CREATE TABLE filmes (
	id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(500) NOT NULL,
    arquivo_filme VARCHAR(100) NOT NULL,
    genero VARCHAR(20) NOT NULL,
    nota INT,
    ano INT,
    diretor VARCHAR(50),
    atores VARCHAR(255),
    duracao INT NOT NULL
);

CREATE TABLE serie (
	id INT AUTO_INCREMENT PRIMARY KEY,
	nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(50) NOT NULL,
    genero VARCHAR(20) NOT NULL,
    nota INT,
    ano INT,
    diretor VARCHAR(50),
    atores VARCHAR(255)
);

CREATE TABLE temporada (
	id INT AUTO_INCREMENT PRIMARY KEY,
    id_serie INT,
    nome VARCHAR(50) NOT NULL,
    CONSTRAINT fk_serie
		FOREIGN KEY (id_serie) REFERENCES serie(id)
);

CREATE TABLE episodio (
	id INT AUTO_INCREMENT PRIMARY KEY,
    id_temporada INT,
    nome VARCHAR(50) NOT NULL,
    arquivo_episodio VARCHAR(100),
    foto_episodio VARCHAR(100),
    numero INT,
    duracao INT
);

CREATE TABLE assistidos (
	id INT AUTO_INCREMENT PRIMARY KEY,
    id_perfil INT,
    id_filme INT,
    id_serie INT,
    id_episodio INT,
    progresso INT,
    concluido BOOLEAN,
    data_inicio DATETIME,
    ultima_visualizacao DATETIME,
    CONSTRAINT fk_perfil_assistiu
		FOREIGN KEY (id_perfil) REFERENCES perfis(id),
	CONSTRAINT fk_filme_assistido
		FOREIGN KEY (id_filme) REFERENCES filmes(id),
	CONSTRAINT fk_serie_assistida
		FOREIGN KEY (id_serie) REFERENCES serie(id),
	CONSTRAINT fk_episodio_assistido
		FOREIGN KEY (id_episodio) REFERENCES episodio(id)
);

CREATE TABLE favoritos (
	id INT AUTO_INCREMENT PRIMARY KEY,
    id_perfil INT,
    id_filme INT,
    id_serie INT,
    data_favorito DATETIME,
    CONSTRAINT fk_perfil_favoritou
		FOREIGN KEY (id_perfil) REFERENCES perfis(id),
	CONSTRAINT fk_filme_favorito
		FOREIGN KEY (id_filme) REFERENCES filmes(id),
	CONSTRAINT fk_serie_favorito
		FOREIGN KEY (id_serie) REFERENCES serie(id)
);