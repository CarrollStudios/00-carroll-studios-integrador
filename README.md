<div align="center">

<img src="https://img.shields.io/badge/🌌_carroll--studios--integrador-8B5CF6?style=for-the-badge&logoColor=white" alt="carroll-studios-integrador" />

<sub>✦ Carroll Studios • Projeto Final de Programação Orientada a Objetos • IFCE Maranguape • 2026.2 ✦</sub>

<br/><br/>

<img src="https://readme-typing-svg.demolab.com?font=Poppins&weight=400&size=16&duration=2400&pause=1200&color=C4B5FD&center=true&vCenter=true&width=620&height=30&lines=Tr%C3%AAs+projetos%2C+uma+s%C3%B3+experi%C3%AAncia;Entre+e+explore+o+universo+Carroll+Studios" alt="Frases sobre o projeto integrador" />

</div>

<img src="./resources/images/star-divider-1.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/🪐_Sobre%20este%20reposit%C3%B3rio-8B5CF6?style=for-the-badge&logoColor=white" alt="Sobre este repositório" /></div>

<br/>

O **carroll-studios-integrador** reúne os três projetos da Organização **Carroll Studios** em uma única aplicação desktop. A proposta é oferecer um portal de entrada no qual cada usuário faz login e, em seguida, pode acessar a Agenda de Contatos ou o jogo **Professor Rogério: Fora de Órbita**.

<img src="./resources/images/star-divider-2.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/🎯_Objetivos-EC4899?style=for-the-badge&logoColor=white" alt="Objetivos" /></div>

<br/>

- Reunir os projetos em uma aplicação com acesso único.
- Autenticar o usuário antes de liberar os módulos.
- Manter os contatos separados por conta.
- Salvar e recuperar o progresso individual no jogo.
- Integrar os projetos preservando suas funcionalidades.
- Facilitar a execução da aplicação em Windows, Linux e macOS.

<div align="center"><img src="https://img.shields.io/badge/🧩_M%C3%B3dulos-EC4899?style=for-the-badge&logoColor=white" alt="Módulos" /></div>

<br/>

| Projeto | Descrição |
| :--- | :--- |
| [01 — Sistema de Login](https://github.com/CarrollStudios/01-sistema-login) | Portal de autenticação e entrada na aplicação. |
| [02 — Agenda de Contatos](https://github.com/CarrollStudios/02-agenda-contatos) | Cadastro, organização, pesquisa e gerenciamento de contatos. |
| [03 — Professor Rogério: Fora de Órbita](https://github.com/CarrollStudios/03-professor-rogerio-fora-de-orbita) | Jogo educativo em que a aluna precisa reconstruir sua nave. |

<img src="./resources/images/star-divider-3.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/🖥️_Fluxo%20da%20aplica%C3%A7%C3%A3o-6D28D9?style=for-the-badge&logoColor=white" alt="Fluxo da aplicação" /></div>

<br/>

<div align="center">

```text
       ┌─────────────────┐
       │  Tela de Login  │
       └────────┬────────┘
                │ Login válido
                ▼
       ┌─────────────────┐
       │  Tela Principal │
       └────────┬────────┘
                │
          ┌─────┴─────┐
          ▼           ▼
   ┌────────────┐ ┌────────────────┐
   │   Agenda   │ │      Jogo      │
   │ de contatos│ │ Professor      │
   └────────────┘ │ Rogério        │
                  └────────────────┘
```

</div>

<div align="center"><img src="https://img.shields.io/badge/✨_Funcionalidades-EC4899?style=for-the-badge&logoColor=white" alt="Funcionalidades" /></div>

<br/>

<div align="center">

| Funcionalidade | Status |
| :--- | :---: |
| Reunir os três projetos em um único repositório | ✅ |
| Tela de login integrada | ✅ |
| Acesso à Agenda e ao jogo pela tela principal | ✅ |
| Separação dos contatos por usuário | ✅ |
| Salvamento e recuperação do progresso por usuário | ✅ |
| Aplicativo portátil Windows com ícone oficial | ✅ |
| Aplicativo portátil Linux | ✅ |
| Empacotamento macOS (ainda não testado) | 🚧 |

</div>

<img src="./resources/images/star-divider-1.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/🛠️_Tecnologias-6D28D9?style=for-the-badge&logoColor=white" alt="Tecnologias" /></div>

<br/>

<div align="center">

☕ **Java** &nbsp;•&nbsp; 🪟 **Java Swing** &nbsp;•&nbsp; 🗄️ **MySQL** &nbsp;•&nbsp; 🐙 **Git & GitHub**

</div>

<img src="./resources/images/star-divider-2.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/📂_Estrutura%20do%20Reposit%C3%B3rio-8B5CF6?style=for-the-badge&logoColor=white" alt="Estrutura do Repositório" /></div>

<br/>

```text
00-carroll-studios-integrador/
├── README.md
├── .gitignore
├── pom.xml
├── iniciar.ps1
├── iniciar.sh
├── empacotar-windows.ps1
├── empacotar-unix.sh
├── config.properties.example
├── ferramentas/
├── src/main/
├── resources/
│   └── images/
│       ├── star-divider-1.svg
│       ├── star-divider-2.svg
│       └── star-divider-3.svg
└── docs/
    └── PLANO-INTEGRACAO.md
```

<img src="./resources/images/star-divider-3.svg" width="100%" alt="" />

<div align="center"><img src="https://img.shields.io/badge/📌_Desenvolvimento-EC4899?style=for-the-badge&logoColor=white" alt="Desenvolvimento" /></div>

<br/>

Os três módulos estão integrados. Login, agenda, progresso do jogo e configuração gráfica do MySQL foram validados manualmente no Windows. A equipe também testou a execução no Linux e confirmou o funcionamento após a correção da autenticação do MySQL. A distribuição utiliza aplicativos portáteis específicos para cada sistema operacional. O macOS ainda não foi testado.

- `main`: versão estável do projeto.
- `yasmim`: branch de desenvolvimento.

<br/>

<div align="center">

✦ **Carroll Studios** • IFCE Maranguape • 2026.2 ✦

</div>

## Como executar o Carroll Studios

O aplicativo portátil inclui o runtime Java. O terminal é utilizado para preparar e gerar o pacote pela primeira vez (ou após atualizar o código). Não é necessário abrir o terminal a cada utilização. Não é necessário WiX nem instalador nativo para este fluxo.

### 1. Clonar o projeto

Instale o Git, abra o terminal na pasta onde deseja guardar o projeto e execute:

```bash
git clone https://github.com/CarrollStudios/00-carroll-studios-integrador.git
cd 00-carroll-studios-integrador
```

A branch principal (`main`) contém a versão destinada à entrega. Não é necessário trocar de branch.

### 2. Windows (Git Bash)

Prepare o JDK 17 e o Maven, caso ainda não estejam disponíveis:

```bash
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./iniciar.ps1 -SomenteDependencias
```

Autorize as instalações necessárias. Se o script solicitar, reabra o terminal na pasta do projeto e execute novamente. Depois de confirmar `Maven disponivel`, gere o aplicativo:

```bash
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./empacotar-windows.ps1
explorer.exe "$(cygpath -w "$PWD/target/distribuicao/CarrollStudios")"
```

No Explorador de Arquivos, abra `CarrollStudios.exe` com dois cliques. Mantenha as pastas `app` e `runtime` junto ao executável.

### 3. Linux e macOS (terminal Bash)

Instale o [JDK 17 completo](https://adoptium.net/) e o [Apache Maven](https://maven.apache.org/install.html) adequados ao sistema e à arquitetura. Confira `java -version`, `mvn -version` e `jpackage --version`.

```bash
bash empacotar-unix.sh
```

- **Linux:** abra `target/distribuicao/CarrollStudios/CarrollStudios.desktop` pelo gerenciador de arquivos, se este aceitar atalhos locais. Pode ser necessário permitir a execução do atalho. Alternativamente, execute `target/distribuicao/CarrollStudios/bin/CarrollStudios`. O atalho utiliza o caminho absoluto da pasta em que foi gerado.
- **macOS:** abra `target/distribuicao/CarrollStudios.app` no Finder. A aplicação local não tem assinatura de distribuição ou notarização; as políticas de segurança do macOS podem restringir a abertura.

O fluxo foi testado no Linux pela equipe. O script para macOS está preparado, mas ainda não foi validado por falta de um computador com esse sistema. Gere o pacote no sistema e arquitetura em que será utilizado.

### 4. MySQL e primeiro acesso

Instale o [MySQL Server](https://dev.mysql.com/downloads/mysql/) localmente, caso ainda não esteja instalado, e mantenha o serviço em execução na porta 3306. Ao abrir o aplicativo, informe um usuário MySQL autorizado a criar os bancos e tabelas e sua senha na janela de configuração. Autorize a criação dos bancos quando solicitada.

Os dados de acesso ao MySQL são guardados em configuração local; não compartilhe esse arquivo. As contas do aplicativo ficam em `~/.carrollstudios/usuarios.txt`. A agenda utiliza o MySQL, e o jogo possui alternativa de salvamento local. Sem MySQL, a agenda fica indisponível.

Após o primeiro acesso, abra o aplicativo diretamente pelo ícone, sem recompilar. Ao gerar uma nova versão, feche o aplicativo antes de rodar o script; a pasta `target` será recriada. Não guarde arquivos pessoais em `target`.

### Estado dos testes

- Windows: integração, persistência por conta, execução portátil, ícone oficial e configuração gráfica do MySQL validados manualmente; recomenda-se repetir o teste após a última correção de autenticação JDBC.
- Linux: execução e conexão com o banco validadas pela equipe após a correção de autenticação.
- macOS: empacotamento previsto, sem teste em equipamento real.
- Instalação do MySQL em uma máquina limpa: validação completa pendente.

Para desenvolvimento, os scripts antigos `iniciar.ps1` e `iniciar.sh` continuam disponíveis. O fluxo recomendado para a entrega é o pacote portátil, sem WiX.
