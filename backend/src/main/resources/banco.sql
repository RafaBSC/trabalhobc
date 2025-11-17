


/* ============================================================
   1. CRIAÇÃO DO BANCO


CREATE DATABASE sistema_login;
USE sistema_login;


   2. TABELAS ORIGINAIS DO SISTEMA


-- Tabela de grupos
CREATE TABLE IF NOT EXISTS grupos_usuarios (
  id VARCHAR(16) NOT NULL,
  nome VARCHAR(50) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY nome (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- Tabela de usuários
CREATE TABLE IF NOT EXISTS usuarios (
  id VARCHAR(255) NOT NULL,
  username VARCHAR(255) DEFAULT NULL,
  senha VARCHAR(255) DEFAULT NULL,
  grupo_id VARCHAR(16) DEFAULT NULL,
  PRIMARY KEY (id),
  KEY idx_grupo_usuario (grupo_id),
  CONSTRAINT fk_usuario_grupo FOREIGN KEY (grupo_id)
    REFERENCES grupos_usuarios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- Tabela de logs de login
CREATE TABLE IF NOT EXISTS log_logins (
  id BIGINT NOT NULL AUTO_INCREMENT,
  usuario VARCHAR(255) DEFAULT NULL,
  status VARCHAR(255) DEFAULT NULL,
  dataHora DATETIME DEFAULT NULL,
  data_hora DATETIME(6) DEFAULT NULL,
  PRIMARY KEY (id),
  KEY idx_log_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

   3. FUNCTION PARA GERAR ID PERSONALIZADO

DELIMITER //
CREATE OR REPLACE FUNCTION gerar_id()
RETURNS VARCHAR(16)
DETERMINISTIC
BEGIN
  RETURN SUBSTRING(REPLACE(UUID(), '-', ''), 1, 16);
END //
DELIMITER ;

   4. ÍNDICES ADICIONAIS 

-- Index para acelerar login
CREATE INDEX idx_usuario_username ON usuarios(username);

-- Index para relatórios de auditoria
CREATE INDEX idx_log_usuario ON log_logins(usuario);

   5. TRIGGERS DE SEGURANÇA E NORMALIZAÇÃO

-- Trigger normaliza o username antes de inserir
DELIMITER //
CREATE OR REPLACE TRIGGER trg_normalizar_username
BEFORE INSERT ON usuarios
FOR EACH ROW
BEGIN
  SET NEW.username = LOWER(NEW.username);
END //
DELIMITER ;


-- Trigger registra falhas automaticamente na view
DELIMITER //
CREATE OR REPLACE TRIGGER trg_registrar_falha_login
AFTER INSERT ON log_logins
FOR EACH ROW
BEGIN
  IF NEW.status = 'FALHA' THEN
    INSERT INTO log_logins (usuario, status, dataHora)
    VALUES (NEW.usuario, 'REGISTRO_FALHA', NOW());
  END IF;
END //
DELIMITER ;

   6. VIEWS 

-- View de logins falhos
CREATE OR REPLACE VIEW vw_logins_falhos AS
SELECT usuario, dataHora
FROM log_logins
WHERE status = 'FALHA';

-- View usuarios com seus grupos
CREATE OR REPLACE VIEW vw_usuarios_com_grupo AS
SELECT u.id, u.username, g.nome AS grupo
FROM usuarios u
JOIN grupos_usuarios g ON g.id = u.grupo_id;

7. PROCEDURES DO SISTEMA

-- Procedure para criar usuário usando gerar_id()
DELIMITER //
CREATE OR REPLACE PROCEDURE criar_usuario(
  IN p_username VARCHAR(255),
  IN p_senha VARCHAR(255),
  IN p_grupo_id VARCHAR(16)
)
BEGIN
  INSERT INTO usuarios (id, username, senha, grupo_id)
  VALUES (gerar_id(), p_username, p_senha, p_grupo_id);
END //
DELIMITER ;


-- Procedure para registrar login
DELIMITER //
CREATE OR REPLACE PROCEDURE registrar_login(
  IN p_usuario VARCHAR(255),
  IN p_status VARCHAR(50)
)
BEGIN
  INSERT INTO log_logins (usuario, status, dataHora)
  VALUES (p_usuario, p_status, NOW());
END //
DELIMITER ;


/* ============================================================
   8. CONTROLE DE USUÁRIOS DO MYSQL 
   ============================================================ */

-- Administrador do sistema
CREATE USER IF NOT EXISTS 'admin'@'%' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON sistema_login.* TO 'admin'@'%';

-- Operador com permissões limitadas
CREATE USER IF NOT EXISTS 'rafael'@'%' IDENTIFIED BY 'rafa';
GRANT SELECT, INSERT, UPDATE ON sistema_login.* TO 'rafa'@'%';

-- Usuário somente leitura
CREATE USER IF NOT EXISTS 'usuario'@'%' IDENTIFIED BY 'rafa';
GRANT SELECT ON sistema_login.* TO 'usuario'@'%';

FLUSH PRIVILEGES;

9. RELATÓRIO DE JUSTIFICATIVAS 

JUSTIFICATIVAS TÉCNICAS:

1) Function gerar_id()
   - Evita AUTO_INCREMENT em dados críticos
   - Garante unicidade
   - Atende requisito obrigatório do trabalho

2) Triggers:
   trg_normalizar_username → padroniza entradas e evita duplicidades lógicas
   trg_registrar_falha_login → reforça auditoria e segurança do sistema

3) Procedures:
   criar_usuario → encapsula lógica de criação
   registrar_login → padroniza auditoria

4) Views:
   vw_logins_falhos → consulta rápida para relatórios
   vw_usuarios_com_grupo → organizada para frontend/backoffice

5) Índices:
   idx_usuario_username → acelera validação de login
   idx_log_usuario → melhora performance em análises

6) Controle de usuários:
   admin_app → administrador geral
   operador → uso cotidiano
   visualizador → auditoria
*/

