# CineManager: Sistema de Gerenciamento de Cinema

![Java](https://img.shields.io/badge/Java-11%2B-blue?style=for-the-badge&logo=java)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-orange?style=for-the-badge&logo=oracle)

## 📖 Sobre o Projeto

O CineManager é uma aplicação desktop desenvolvida em Java, que simula um sistema de gerenciamento para uma rede de cinemas. O projeto foi construído com foco na aplicação de conceitos de Orientação a Objetos, padrões de projeto e uma arquitetura em camadas para garantir um código limpo, coeso e de fácil manutenção.

A aplicação oferece duas experiências distintas, de acordo com o perfil do usuário: uma para o **Administrador** do sistema e outra para o **Cliente** final.

## ✨ Funcionalidades

### 👤 Painel do Administrador
- **Gerenciamento de Filmes:** Funcionalidades de Criar, Ler, Atualizar e Remover (CRUD) filmes do catálogo.
- **Gerenciamento de Sessões:** Agendamento de novas sessões para os filmes existentes e remoção de sessões agendadas.
- **Interface Centralizada:** Todas as funcionalidades administrativas são acessíveis através de uma tela com abas para facilitar a navegação.

### 🎬 Portal do Cliente
- **Catálogo de Filmes:** Visualização dos filmes em cartaz, com pôsteres, sinopse, gênero e duração.
- **Consulta de Sessões:** Acesso à lista de horários e salas disponíveis para um filme selecionado.
- **Compra de Ingressos:** Simulação de compra de ingressos para sessões com assentos disponíveis.
- **Autenticação:** Sistema de login e cadastro para clientes.

## 🛠️ Tecnologias e Arquitetura

O projeto foi estruturado utilizando uma arquitetura em camadas para separar responsabilidades, tornando o sistema mais robusto e flexível.

- **Linguagem:** **Java 11+**
- **Interface Gráfica:** **Java Swing** para a construção de todas as telas da aplicação.
- **Persistência de Dados:** **Serialização de Objetos Java**, salvando o estado dos dados em arquivos binários (`.dat`).

### Padrões de Projeto Aplicados

- **DAO (Data Access Object):** Acesso aos dados foi abstraído em classes DAO (`FilmeDado`, `SessaoDado`, `UsuarioDado`). A UI interage com estas classes sem conhecer os detalhes da implementação da persistência. Isso permite que a fonte de dados seja alterada no futuro (ex: para um banco SQL) sem impactar o resto do sistema.
- **Singleton:** Aplicado na classe `UsuarioDado` para garantir que exista apenas uma instância gerenciando o arquivo de usuários, evitando conflitos de acesso e garantindo consistência dos dados em toda a aplicação.
- **Camada de Serviço:** A lógica de negócio, como o processo de venda, foi isolada na classe `VendasServico`. Ela orquestra as operações entre a UI e a camada de dados, mantendo o código das telas mais limpo.
- **Herança e Polimorfismo:** Utilizados na modelagem dos usuários. A classe abstrata `Usuario` define um contrato que é implementado por `Cliente` e `Administrador`, permitindo que o sistema trate diferentes tipos de usuários de forma polimórfica, por exemplo, na tela de login.


### Credenciais para Demonstração

O sistema já vem com dados pré-carregados para facilitar os testes e a demonstração.

#### Administrador
- **Login:** `admin`
- **Senha:** `admin`

#### Cliente
- **Login:** `teste`
- **Senha:** `123`

## 🖼️ Telas da Aplicação

**Tela de Login**

*<img src="docs\imagens\TelaLogin.png" width="600"/>*

**Tela de Cadastro**

*<img src="docs\imagens\TelaCadastro.png" width="600"/>*

**Painel do Administrador**

*<img src="docs\imagens\GerenciarSessoesa.png" width="800"/>*

*<img src="docs\imagens\GerenciadorFilme.png" width="800"/>*

**Portal do Cliente**

*<img src="docs\imagens\FilmeEmCartaz.png" width="800"/>*