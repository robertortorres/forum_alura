-- password for all: 123456
-- BCrypt hash generated for "123456":
-- $2a$10$3tQYpXJz8sWlQb7EwGQh0e4cK8SyoWq3gQp3Hk9VfS9oO9JqG7q7K
INSERT INTO usuarios (id, nome, email, senha, role) VALUES
  (1, 'Alice', 'alice@forum.com', '$2a$10$3tQYpXJz8sWlQb7EwGQh0e4cK8SyoWq3gQp3Hk9VfS9oO9JqG7q7K', 'USER'),
  (2, 'Bob',   'bob@forum.com',   '$2a$10$3tQYpXJz8sWlQb7EwGQh0e4cK8SyoWq3gQp3Hk9VfS9oO9JqG7q7K', 'USER');

INSERT INTO cursos (id, nome) VALUES
  (1, 'Java'),
  (2, 'Spring Boot'),
  (3, 'Segurança');

INSERT INTO topicos (id, titulo, mensagem, data_criacao, status, autor_id, curso_id) VALUES
  (1, 'Primeiro tópico', 'Bem-vindo ao Fórum Hub!', CURRENT_TIMESTAMP(), 'ABERTO', 1, 1),
  (2, 'Dúvida sobre JWT', 'Como validar o token no filtro?', CURRENT_TIMESTAMP(), 'ABERTO', 2, 2);
