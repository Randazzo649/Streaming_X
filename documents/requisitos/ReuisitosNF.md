# Requisitos Não Funcionais para Streaming Web

RNF1 - O servidor do sistema deve processar 200 requisições ativas simultaneamente.

RNF2 - O servidor do sistema deve manter até 8000 conexões abertas.

RNF3 - O servidor deve permitir colocar até 100 requisições na fila de espera.

RNF4 - O sistema deve ter portabilidade para sistemas web e mobile.

RNF5 - O sistema deve estar disponível para login e streaming de mídia 99,9% do tempo por mês sem contar a manutenção do sistema.

RNF6 - As credenciais e dados pessoais do usuário devem ser protegidos por criptografia pelo método de ... 

RNF7 - O sistema deve estar em conformidade com a Lei Geral de Proteção de Dados (Lei nº 13.709/2018).

RNF8 - A reprodução de mídia deve inicar em até 5 segundos após a solicitação do usuário.

RNF9 - A taxa de rebuffering não deve ultrapassar 1% do tempo total de reprodução da mídia.

RNF10 - As telas de catálogo e os resultados de busca devem ser carregados em até 5 segundos em pelo menos 95% das requisições, com até 8000 usuários simultâneos

RNF11 - Após o login, a tela inicial deve exibir a estrutura principal e as primeiras fileiras de conteúdo (títulos e capas visíveis na tela) em até 5 segundos, em pelo menos 95% dos 
acessos. Os demais conteúdos podem ser carregados progressivamente conforme o usuário navega.

RNF12 - Durante a reprodução, o sistema deve registrar o ponto de reprodução do usuário em até 5 segundos após a pausa ou o encerramento da reprodução.

## Desenvolvido Por

- Bruno