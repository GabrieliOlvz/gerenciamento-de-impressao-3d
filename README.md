# Gerenciamento de Impressão 3D

Sistema desktop desenvolvido em Java para auxiliar no cadastro, cálculo de produto e gerenciamento de impressões 3D.

O projeto foi desenvolvido como trabalho da disciplina de Programação, com o objetivo de aplicar conceitos de programação orientada a objetos, interfaces gráficas e integração com banco de dados.

## Funcionalidades

- **Tela inicial:** apresenta um resumo das impressões cadastradas, separadas por status.
- **Cadastro de impressões:** permite registrar informações como modelo, material, cor, quantidade, filamento utilizado, tempo de impressão e status.
- **Calculadora de custos:** realiza cálculos relacionados ao consumo de filamento, energia, depreciação, embalagem e lucro, apresentando o valor por peça e o valor final.
- **Gerenciamento de impressões:** permite visualizar, editar e excluir os registros cadastrados.
- **Armazenamento de dados:** salva as informações em um banco de dados local, mantendo os registros mesmo após fechar o sistema.

## Tecnologias utilizadas

- Java
- Java Swing
- SQLite
- JDBC
- NetBeans IDE

## Banco de dados

O sistema utiliza SQLite para armazenar os registros localmente. O banco de dados é criado automaticamente na primeira conexão com o sistema, sem a necessidade de instalar ou configurar um servidor de banco de dados.

## Instalação e configuração

Para executar o projeto pelo NetBeans, é necessário ter o Java e o NetBeans IDE instalados.

### 1. Clonar o repositório

```bash
git clone https://github.com/GabrieliOlvz/gerenciamento-de-impressao-3d.git
```

### 2. Instalar o driver SQLite JDBC

O projeto utiliza o driver SQLite JDBC da biblioteca Xerial para permitir a comunicação entre Java e SQLite.

- Acesse a página de versões: [SQLite JDBC - Xerial](https://github.com/xerial/sqlite-jdbc/releases/tag/3.54.1.0).
- Baixe o arquivo `sqlite-jdbc-3.54.1.0.jar`.

### 3. Adicionar a biblioteca ao NetBeans

- Abra o projeto no NetBeans.
- Clique com o botão direito em **Libraries** (Bibliotecas).
- Selecione **Add JAR/Folder**.
- Localize e selecione o arquivo `sqlite-jdbc-3.54.1.0.jar` baixado.
- Confirme a adição da biblioteca.

### 4. Executar o projeto

Após adicionar a biblioteca, faça a limpeza e a compilação do projeto (**Clean and Build**) e execute a aplicação pela classe principal.

O banco de dados `impressao3d.db` será criado automaticamente na primeira conexão.

## Apresentação do projeto

Vídeo demonstrativo com a apresentação das funcionalidades e da estrutura do código:

[Assistir à apresentação do projeto](https://youtu.be/vwmV8QWVSE4)

## Repositório

[Gerenciamento de Impressão 3D](https://github.com/GabrieliOlvz/gerenciamento-de-impressao-3d)
