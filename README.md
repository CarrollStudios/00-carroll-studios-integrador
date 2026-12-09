# Carroll Studios — Projeto Integrador

Aplicação desktop em Java que reunirá três projetos do grupo Carroll Studios em um único ponto de entrada:

1. **Sistema de login** — autenticação dos usuários.
2. **Agenda de contatos** — cada conta acessa somente seus próprios contatos.
3. **Professor Rogério: Fora de Órbita** — jogo com progresso individual por conta.

> **Status:** repositório integrador criado. A integração ainda está em planejamento e auditoria; os projetos originais serão preservados enquanto avaliamos sua estrutura e compatibilidade.

## Objetivo

Ao iniciar o programa, a pessoa usuária fará login. Depois da autenticação, verá uma tela principal com acesso à Agenda de Contatos e ao jogo. O sistema deverá manter os dados e o progresso associados à conta autenticada.

## Repositórios de origem

- [Sistema de Login](https://github.com/CarrollStudios/01-sistema-login)
- [Agenda de Contatos](https://github.com/CarrollStudios/02-agenda-contatos)
- [Professor Rogério: Fora de Órbita](https://github.com/CarrollStudios/03-professor-rogerio-fora-de-orbita)

Os repositórios de origem não serão modificados como parte desta etapa inicial.

## Diretrizes de arquitetura

- Manter Java como linguagem principal e reaproveitar os módulos existentes sempre que for seguro.
- Usar MySQL para persistência local, após conferir os DAOs, scripts SQL e modelos atuais.
- Associar contatos e progresso ao nome de usuário autenticado. O banco deverá garantir que nomes de usuário sejam únicos e que a associação seja consistente.
- Não armazenar senhas em texto puro; preservar ou adotar armazenamento com hash e salt.
- Centralizar e padronizar a configuração da conexão com o banco, sem versionar senhas ou credenciais.
- Verificar dependências, versão do Java e configuração de build antes de escolher a estrutura definitiva.
- Preparar distribuição multiplataforma para Windows, Linux e macOS, incluindo um runtime Java quando viável.

## Banco de dados e primeiro uso

A aplicação deverá verificar se o MySQL está instalado, se o serviço está acessível e se a estrutura do banco está preparada. Quando faltar algum requisito, deverá explicar o que é necessário e orientar a configuração, solicitando confirmação antes de executar ações de instalação ou alteração no computador.

Cada instalação terá seu próprio banco local. Portanto, os dados não serão sincronizados automaticamente entre computadores diferentes. Sincronização exigiria um servidor compartilhado ou outro mecanismo adicional.

## Estrutura planejada

A organização final será definida após a auditoria dos três projetos. A intenção é separar responsabilidades em módulos, por exemplo:

- autenticação e sessão;
- tela inicial / navegação;
- agenda de contatos;
- jogo e progresso;
- configuração e acesso ao banco de dados.

Não duplicar classes ou mover arquivos dos projetos originais antes de mapear dependências e conflitos.

## Desenvolvimento

- `main`: versão estável e integrada.
- `yasmim`: branch de desenvolvimento para a implementação inicial.

Mudanças maiores deverão ser revisadas antes de entrar em `main`.

## Próximas etapas

1. Auditar a estrutura, o código, os arquivos SQL e as dependências dos três repositórios.
2. Definir a versão Java e a ferramenta de build compatíveis.
3. Planejar o modelo de dados unificado e a migração sem perda de dados.
4. Integrar login, agenda e jogo gradualmente.
5. Testar isolamento de dados entre contas e retomada do progresso.
6. Preparar e testar os pacotes de distribuição em cada sistema operacional.

## Segurança

Arquivos locais de configuração com credenciais, senhas, chaves e dados pessoais não devem ser enviados ao Git. Use arquivos de exemplo sem segredos e mantenha as credenciais reais fora do controle de versão.
