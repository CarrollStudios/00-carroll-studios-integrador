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
| Reunir os três projetos em um único repositório | 🚧 |
| Tela de login integrada | 🚧 |
| Acesso à Agenda e ao jogo pela tela principal | 🚧 |
| Separação dos contatos por usuário | 🚧 |
| Salvamento e recuperação do progresso por usuário | 🚧 |
| Preparação para Windows, Linux e macOS | 🚧 |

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

Este repositório está em fase de integração. Antes de unir os códigos, serão analisadas as estruturas, dependências, versões do Java e formas de armazenamento de cada projeto. As funcionalidades serão integradas e testadas gradualmente.

- `main`: versão estável do projeto.
- `yasmim`: branch de desenvolvimento.

<br/>

<div align="center">

✦ **Carroll Studios** • IFCE Maranguape • 2026.2 ✦

</div>

## Inicialização assistida (em testes)

- Windows: abra o PowerShell na pasta do projeto e execute `powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File .\iniciar.ps1` ou tente abrir `iniciar.bat`. Se uma política corporativa bloquear scripts, consulte o administrador; não desative a política global.
- Linux/macOS: execute `bash iniciar.sh` na pasta do projeto.
- O inicializador verifica Java, javac, Maven e a porta local 3306. A porta aberta não comprova que o servidor seja MySQL nem que as credenciais estejam corretas. É necessário JDK 17 ou superior.
- No Windows, o WinGet pode auxiliar na instalação de Java e Maven; em outros casos são abertas instruções oficiais. O MySQL exige configuração assistida pelo instalador oficial. Após instalar, reabra o terminal e execute novamente.
- Configure um usuário MySQL local autorizado a criar os bancos e tabelas do projeto em `config.properties`, seguindo o exemplo. Não publique credenciais. Não exponha o servidor à internet.
- A execução usa Maven para compilar e iniciar a classe principal do integrador. A instalação e a execução ainda precisam ser validadas em cada sistema operacional.
