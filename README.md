# 📝 Gerenciador de Tarefas (To-Do List) com Persistência em SQL

Este é um sistema de gerenciamento de tarefas em console desenvolvido em Java. O projeto foi criado com o objetivo de praticar conceitos de Orientação a Objetos, manipulação banco de dados SQL e o uso de Streams do Java 8+.

Este projeto é uma evolução natural do estudo acerca da persistencia de dados, onde passa a ser utilizado o PostgreeSQL para armazenar e manipular dados de forma definitiva.

---

## 🚀 Funcionalidades

- **Criar Tarefas:** Adiciona novas tarefas à lista.
- **Listar Tarefas:** Exibe todas as tarefas cadastradas no sistema.
- **Concluir Tarefa:** Altera o status de uma tarefa específica para "Concluída".
- **Excluir Tarefa:** Remove permanentemente uma tarefa do sistema.
- **Persistência de dados em SQL:** Salva o estado atual das tarefas automaticamente e recarrega os dados ao iniciar o programa, sem duplicar registros.

---

## 🛠️ Tecnologias Utilizadas

- **Java 25.0.3**
- **Java Streams API** (para filtragem e busca de dados)
- **PostgreSQL** (banco de dados relacional)
- **JDBC (Java Database Connectivity)** (comunicação com o banco)
- **Maven** (gerenciador de dependências)

---

## 📊 Estrutura do Banco de Dados

Antes de rodar a aplicação, certifique-se de criar a tabela abaixo no seu banco de dados PostgreSQL:

```sql
CREATE TABLE tasks (
    id SERIAL PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    concluida BOOLEAN NOT NULL DEFAULT FALSE
);
```

---

## 📋 Como Executar o Projeto

### Pré-requisitos
- **Java JDK 17** (ou superior) instalado na sua máquina.
- **Apache Maven** (instalado e configurado nas variáveis de ambiente.)
- **PostgreSQL** (rodando localmente)

### Passo a passo
1. Clone este repositório no seu computador ou baixe a pasta do projeto:
```bash
   git clone https://github.com/evs-coder/TaskManager-SQL.git
   ```

2. Navega até a pasta do projeto:

```Bash
   cd TaskManager-SQL
```
3. Compile e rode o arquivo principal:

```Bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="com.estudos.taskmanager.Main"
``` 

## 🧠 Aprendizados neste projeto
Este projeto marcou a minha evolução em:

- **Manipulação de dados com SQL:** Criação, leitura, atualização e remoção (CRUD) de dados integrados ao java. 
- **Gerenciamento seguro de recursos:** Utilização do try-with-resources para abrir e fechar conexões com o banco de dados de forma segura, evitando vazamento de memória.
- **Segurança com o PreparedStatement:** Proteção do banco de dados contra SQL injection;
- **Consumo estruturado com o ResultSet:** Substituição da leitura manual de arquivos texto (onde era necessário fazer `split` e conversões manuais) pelo uso do `ResultSet`, permitindo mapear os registros do banco de dados direto para objetos Java através de tipos nativos (como `.getString()` e `.getBoolean()`).
- **Arquitetura SOLID:** Separação de responsabilidades isolando a lógica de acesso ao banco de dados na camada repository.


Desenvolvido com 💻 por Elvis Lima.