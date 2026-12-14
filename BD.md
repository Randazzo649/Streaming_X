# Levantamento do BD para Streaming Web

// ----- Tabelas ---- //

-- Usuarios

|ID| Nome | email | senha | Data_cadastro | ADMIN |

| int | VARCHAR(50) | VARCHAR(150) | VARCHAR(255) | DATETIME | Bool |

-- Perfis

| id_usuario (FK) | id_peril | Nome_perfil | foto |

| int | int | varchar(50) | varchar(100) |

# "foto": caminho da pasta no servidor

-- Filmes

|id |nome | descrição | filme | genero |nota | ano | diretor | atores |

|int | varchar(100) | varchar(500) | Varchar(100) | varchar(20) | int | int | varchar(50) | varchar(50) |

# "filme": caminho da pasta no servidor

-- Serie

| id |nome | descrição | genero | nota | ano | diretor | atores |
| int | varchar(100) | varchar(500) | varchar(20) | int | int | varchar(50) | varchar(50) |

-- temporada

| id | id_serie (FK) | nome |

-- episodio

| id | id_temporada (FK) | nome |
