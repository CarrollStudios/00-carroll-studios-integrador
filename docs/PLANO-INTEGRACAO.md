# Plano de integração

Este documento registra decisões e pontos que precisam ser confirmados durante a auditoria. Ele não substitui a análise do código-fonte.

## Escopo funcional

1. A aplicação inicia na tela de login.
2. Após autenticação, a aplicação abre um painel principal.
3. O painel oferece acesso à Agenda de Contatos e ao jogo.
4. A agenda lista e altera apenas contatos pertencentes à conta autenticada.
5. O jogo recupera e atualiza o progresso da conta autenticada.

## Decisões preliminares

- **Identificação da conta:** usar o nome de usuário como identificador de associação, desde que a unicidade seja garantida no banco e que a regra de comparação (maiúsculas/minúsculas) seja uniforme.
- **Persistência:** manter MySQL como destino principal, mas primeiro verificar quais dados cada projeto já grava e em qual formato.
- **Progresso do jogo:** auditar os DAOs, tabelas e a classe de progresso baseada em arquivo antes de escolher uma única fonte de verdade. Não remover persistência existente sem entender seu uso.
- **Configuração:** padronizar nomes e carregamento dos arquivos de configuração; credenciais reais ficam fora do Git.
- **Distribuição:** avaliar empacotamento por sistema operacional (Windows, Linux e macOS) depois de confirmar Java, dependências e ferramenta de build.

## Auditoria técnica necessária

- Versão de Java usada em cada projeto.
- Estrutura de pastas e pacotes.
- Classes de inicialização e navegação.
- Bibliotecas externas e versões.
- Configurações do Eclipse e eventuais módulos Java.
- DAOs, modelos, scripts SQL e chaves/relacionamentos.
- Estratégia atual de autenticação e armazenamento de senha.
- Todas as formas de salvar e recuperar progresso do jogo.
- Arquivos de configuração e credenciais que não podem ser versionados.

## Regras de segurança e integridade

- Nunca salvar senhas em texto puro.
- Não permitir que uma conta consulte ou altere dados pertencentes a outra.
- Validar a propriedade dos dados no acesso ao banco, não apenas ocultar informações na interface.
- Fazer backup antes de qualquer migração de dados.
- Não alterar os três repositórios de origem sem autorização explícita.
- Testar login, agenda e progresso com pelo menos duas contas diferentes.

## Critérios para considerar a integração funcional

- Login válido abre o painel; login inválido não abre.
- Cada conta vê somente seus próprios contatos.
- O jogo recupera o progresso da conta atual e não o de outra conta.
- Encerrar e abrir novamente a aplicação preserva os dados esperados.
- A aplicação informa claramente quando o MySQL ou a configuração necessária estiver ausente.
- O processo de instalação é documentado e testado nos sistemas operacionais suportados.
