# Auditoria técnica inicial

**Escopo:** leitura dos três repositórios de origem, sem modificar seus arquivos.

> Esta é uma primeira auditoria estática do conteúdo versionado no GitHub. Ainda precisamos compilar e executar os projetos para confirmar erros de build e comportamento em tempo de execução.

## 1. Sistema de Login

**Estrutura identificada**
- Modelo `br.edu.modelo.Usuario`.
- Serviço `br.edu.servico.UsuarioService`.
- Persistência `br.edu.persistencia.UsuarioDAO`.
- Segurança `br.edu.seguranca.HashSenha`.

**Persistência e segurança**
- O cadastro e a autenticação usam o arquivo local `usuarios.txt`, não MySQL.
- O DAO gera um ID numérico sequencial e grava usuário, salt e hash.
- A senha é protegida com PBKDF2-HMAC-SHA256, salt aleatório e 210.000 iterações.
- A busca de usuário compara o nome exatamente, diferenciando maiúsculas e minúsculas.

**Pontos a verificar**
- O arquivo `Principal.java` está em um caminho de pasta diferente do pacote declarado e importa classes de interface que não aparecem no inventário versionado atual.
- O arquivo contém classe `Main`, embora o caminho seja `Principal.java`.
- Precisamos confirmar quais telas de login/cadastro estão no estado atual do projeto e qual é a classe de inicialização correta.
- A migração para MySQL deverá preservar o mecanismo de hash; não devemos armazenar senha em texto puro.

## 2. Agenda de Contatos

**Há duas implementações no repositório**
- Uma implementação de back-end com DAO, controller, modelos e scripts SQL.
- Uma interface Swing mais recente, com telas em `src/ui` e modelo próprio em `src/model`.

**Persistência**
- O DAO trabalha com MySQL e filtra operações pelo campo `login_usuario`.
- Consultas por ID, edição e exclusão também incluem o login do proprietário, o que é importante para separar os dados entre contas.
- A tela Swing atualmente inicia com contatos de exemplo em memória; o próprio comentário de `TelaInicial` indica que o carregamento do banco ainda seria conectado.
- A classe `Main` da interface abre `JanelaAgenda`, sem autenticação ou identificação de usuário.

**Incompatibilidades identificadas**
- `ContatoDAO.java` declara pacote `br.edu.dao`, mas está dentro de `src/banco/dao`.
- O DAO importa `br.edu.conexao.ConexaoMySQL`, mas a classe de conexão versionada declara pacote `banco` e está em `src/banco/ConexaoMySQL.java`.
- Existem modelos duplicados: `br.edu.modelo.Contato` e `model.Contato`. A interface Swing usa o segundo; o DAO usa o primeiro.
- O projeto também possui uma implementação de terminal em `br.edu.Principal` que inicia a agenda com o login fixo `adm`.
- O script inicial de criação da tabela não contém a coluna `categoria`, embora a inicialização Java e outro script trabalhem com essa coluna. A sequência de scripts precisa ser documentada e validada.
- A configuração usa as propriedades `db.url`, `db.usuario` e `db.senha`.

## 3. Professor Rogério: Fora de Órbita

**Estrutura identificada**
- Jogo Swing organizado em cenas.
- Camada de persistência com modelos e DAOs para partidas, tentativas de fase, tentativas de puzzle e eventos.
- Scripts SQL para as tabelas de fases, peças, tipos de puzzle e progresso.

**Duas formas diferentes de persistência**
- A classe `jogo.Progresso` salva o estado completo em `professor-rogerio-progresso.properties`, dentro da pasta pessoal do sistema operacional.
- As cenas do jogo consultam diretamente os métodos estáticos de `Progresso`.
- Os DAOs MySQL existem, mas a busca inicial nas classes de cena e fluxo do jogo não encontrou chamadas a esses DAOs.
- Portanto, o progresso efetivamente utilizado pelo fluxo atual do jogo é o arquivo local, não as tabelas MySQL.

**Ponto de integração**
- A tabela `partida` possui `id_usuario INT`.
- O DAO de partida recebe `int idUsuario`.
- O login atual gera um ID numérico no arquivo `usuarios.txt`, mas esse ID ainda não está em uma tabela MySQL compartilhada.
- A classe `Progresso` usa estado estático e um único arquivo com nome fixo por computador; sem adaptação, contas diferentes no mesmo computador compartilhariam o mesmo progresso.

**Configuração**
- A conexão do jogo usa as propriedades `URL`, `USUARIO` e `SENHA`, diferentes das propriedades da Agenda.
- O projeto usa `java.desktop`, `java.sql` e o MySQL Connector/J.

## 4. Decisões recomendadas antes de integrar

1. Criar uma única tabela de usuários no MySQL e migrar o cadastro/autenticação para ela, preservando PBKDF2 e salt.
2. Manter o nome de usuário como identificador de login único. Podemos usar um ID numérico interno no banco para relacionamentos, sem exigir que a pessoa usuária conheça esse número.
3. Fazer a Agenda receber a conta autenticada e conectar sua interface Swing ao DAO, removendo contatos fictícios da inicialização quando a integração estiver pronta.
4. Adaptar o jogo para receber a identidade da conta e substituir o estado global estático de `Progresso` por um estado associado à partida/usuário.
5. Definir uma única estratégia de persistência do jogo. O banco deve ser a fonte principal do progresso; não devemos manter o arquivo global como segunda fonte concorrente.
6. Padronizar as propriedades de configuração e centralizar a criação de conexões.
7. Definir a estrutura de build e dependências somente após compilar cada projeto e corrigir os problemas de pacote/importação encontrados.

## 5. Próxima etapa técnica

Antes de mover arquivos para o integrador:
- confirmar qual versão de cada interface está sendo usada;
- compilar os projetos de origem e registrar erros;
- revisar todos os scripts SQL em ordem;
- desenhar o modelo unificado de usuários, contatos e progresso;
- então iniciar a integração em módulos, mantendo os repositórios originais intactos.
