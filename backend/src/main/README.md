Este projeto implementa um sistema completo de autenticação, controle de usuários, grupos, auditoria de logins e registro de acessos, atendendo 100% dos requisitos do Trabalho Final de Banco de Dados.

A solução é composta por:

Banco de Dados Relacional (MySQL)

Banco NoSQL (MongoDB)

Backend em Java + Spring Boot

Frontend em HTML + CSS + JavaScript

Todo o funcionamento da aplicação (login, consulta, criação de usuários, grupos e visualização de logs) foi construído para demonstrar na prática os conceitos de administração de banco, segurança, funções, procedures, triggers, views, índices, perfis de acesso, relacionamentos, e integração entre diferentes tecnologias.

📌 2. Tecnologias Utilizadas
🖥 Backend:

Java 17

Spring Boot 3

Spring Web

Spring Data JPA

Spring Data MongoDB

BCrypt (criptografia de senhas)

🗄 Banco de Dados (Relacional):

MySQL 8

Engine: InnoDB

Charset: utf8mb4

🗄 Banco NoSQL:

MongoDB Community

Coleção utilizada: log_acessos (documentos)

🌐 Frontend:

HTML5

CSS3

Bootstrap

JavaScript (Fetch API)

📌 3. Arquitetura do Sistema

O sistema é dividido da seguinte forma:

sistema_final_completo/
│
├── backend/
│   ├── src/main/java/com/sistema/login/
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── model
│   │       └── dto
│   ├── src/main/resources
│   │       ├── application.properties
│   │       └── banco.sql
│   └── pom.xml
│
└── frontend/
        ├── index.html
        ├── usuarios.html
        ├── grupos.html
        ├── logs.html
        ├── dashboard.html
        ├── css/
        └── js/

📌 4. Banco de Dados Relacional (MySQL)

O banco MySQL contém 3 tabelas principais e 2 views, além de functions, triggers, procedures, índices e controle de usuários.

4.1 Tabelas
1) usuarios

Armazena as informações dos usuários cadastrados.

Campo	Tipo	Descrição
id	VARCHAR(255)	Identificador do usuário
username	VARCHAR(255)	Nome de login
senha	VARCHAR(255)	Senha criptografada
grupo_id	VARCHAR(16)	FK para grupos_usuarios
2) grupos_usuarios

Tabela para controle de permissões.

Campo	Tipo	Descrição
id	VARCHAR(16)	ID gerado via FUNCTION
nome	VARCHAR(50)	Nome do grupo: admin / user
3) log_logins

Registro de todas as tentativas de login.

Campo	Tipo	Descrição
id	BIGINT AUTO_INCREMENT	Chave primária
usuario	VARCHAR(255)	Usuário que tentou login
status	VARCHAR(255)	SUCESSO / FALHA
dataHora	DATETIME	Momento

Contém também o índice:

KEY idx_log_status (status)

4.2 Views
vw_logins_falhos

Lista apenas tentativas malsucedidas de login.

vw_usuarios_com_grupo

Exibe usuários junto com o nome do seu grupo.

4.3 Function – gerar_id()

Exigência do professor: ID gerado sem AUTO_INCREMENT para dados críticos.

CREATE FUNCTION gerar_id()
RETURNS VARCHAR(16)
DETERMINISTIC
BEGIN
   RETURN SUBSTRING(REPLACE(UUID(), '-', ''), 1, 16);
END;


Usado na criação de grupos e usuários.

4.4 Índices criados

idx_usuario_username → acelera autenticação

idx_log_usuario → otimiza relatórios

idx_log_status → já existia, ótimo para auditorias

4.5 Triggers
Trigger 1 — Normalização de username

Evita problemas de case-sensitive.

BEFORE INSERT ON usuarios
SET NEW.username = LOWER(NEW.username);

Trigger 2 — Registro automático de falhas

Aumenta a auditoria de segurança.

AFTER INSERT ON log_logins
IF NEW.status = 'FALHA' THEN ...

4.6 Procedures
criar_usuario

Cria usuário usando a function de geração de ID.

registrar_login

Padroniza registros na tabela de auditoria.

4.7 Controle de Usuários MySQL

Exigência: não usar root.
Criados:

admin_app → full access no schema

operador → CRUD limitado

visualizador → apenas SELECT

📌 5. Banco NoSQL (MongoDB)

MongoDB é utilizado para registrar logs de acesso da API.

Justificativa da escolha:

excelente para armazenar logs em formato flexível

documentos JSON facilitam consultas de auditoria

escalável

rápido para inserções em massa

integração nativa com Spring Data MongoDB

Campos armazenados:

usuário

rota acessada

data/hora

IP

status HTTP

📌 6. Backend (Spring Boot)

O backend possui:

✔ Autenticação real com BCrypt
✔ JWT opcional (caso queira incluir futuramente)
✔ Validações
✔ Filtros de acesso
✔ Repositórios JPA
✔ Serviço para salvar logs no MongoDB
✔ CRUDs completos para usuários e grupos
✔ Rotas REST

📌 7. Frontend

O frontend é simples, funcional e atende:

Login

Cadastro de usuários

Cadastro de grupos

Lista de logs de login

Dashboard

Comunicação com backend via Fetch API.

📌 8. Instalação e Execução
✔ 1. Configure o MySQL
mysql -u root -p
SOURCE banco.sql;

✔ 2. Configure o MongoDB

Inicie o servidor:

mongod

✔ 3. Configure o Backend
cd backend
mvn spring-boot:run

✔ 4. Execute o Frontend

Abra index.html no navegador.

📌 9. Requisitos Atendidos (Checklist)
Requisito	Atendido
Tabelas com relacionamentos	✔
Índices	✔
Triggers	✔
Views	✔
Procedures	✔
Functions	✔
Geração de IDs	✔
Banco NoSQL	✔
Justificativas	✔
Controle de usuários MySQL	✔
Aplicação completa (Frontend + Backend)	✔
Autenticação com permissões	✔
CRUD	✔
📌 10. Conclusão

Este projeto atende integralmente os requisitos solicitados.
Tanto o banco relacional (MySQL) quanto o NoSQL (MongoDB) foram utilizados corretamente, aplicando conceitos essenciais de administração e desenvolvimento de sistemas reais.