# Levantamento do BD para Streaming Web

// ----- Tabelas ---- //

# Usuarios

|ID| Nome | email | senha | Data_cadastro | ADMIN |

| int | VARCHAR(50) | VARCHAR(150) | VARCHAR(255) | DATETIME | Bool |

# Perfis

| id_usuario (FK) | id_perfil | Nome_perfil | foto |

| int | int | varchar(50) | varchar(100) |

> "foto": caminho do arquivo na pasta dentro do servidor

# Filmes

|id |nome | descrição | arquivo_filme | genero | nota | ano | diretor | atores | duracao |

|int | varchar(100) | varchar(500) | Varchar(100) | varchar(20) | int | int | varchar(50) | varchar(50) | int |

> "arquivo_filme": caminho do arquivo na pasta dentro do servidor

# Serie

| id |nome | descrição | genero | nota | ano | diretor | atores |

| int | varchar(100) | varchar(500) | varchar(20) | int | int | varchar(50) | varchar(50) |

# Temporada

| id | id_serie (FK) | nome |

# Episodio

| id | id_temporada (FK) | nome | arquivo_episodio | numero | duracao |

| int | int | varchar(100) | varchar (100) | int | int |

> duração em segundos, "arquivo_episodio": caminho do arquivo na pasta dentro do servidor

# Favoritos

| id | id_perfil (FK) | id_filme (FK) | id_serie (FK) | data_favorito |

| int | int | int | int | datetime |

# Assistidos

| id | id_perfil (FK) | id_filme (FK) | id_episodio (FK) | progresso | concluido | data_inicio | ultima_visualizacao |

| int | int | int | int | int | bool | datetime | datetime |
