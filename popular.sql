use biblioteca;

insert into usuario (id, nome, login, senha, tipo_usuario) values
(1, 'Admin', 'admin', '$2a$12$L9dKa6jY5uyRKYCSsJqAqu/D5mB/rE7ffEhdza4oRvc0HjB0wnHxK', 'ADMINISTRADOR'),
(2, 'João Silva', 'joaos', '$2a$12$/ejX2iN1jNu.zqWNvzfT1.MgcpqQdq1LdUbvbkvMKVh.pkDGfypOa', 'LEITOR'),
(3, 'Maria Oliveira', 'mariao', '$2a$12$/9flXWcC7nnKOUqbWOsNg.JUtafUtZJqh8ZGPq9376VzRKSfLaUlW', 'LEITOR'),
(4, 'Carlos Santos', 'carloss', '$2a$12$G3ogeY4.TTVYUx33veAmj.Zse7W2wf3.WGfUEADbc1eWAQybA1KZy', 'LEITOR'),
(5, 'Ana Paula', 'anap', '$2a$12$kO.tXYG5YvnEPRlxI6NkKOlddF1Z915VzKCvyrq1nlSBmBbuF/reS', 'LEITOR'),
(6, 'Pedro Costa', 'pedroc', '$2a$12$T3sD7tlCseYZmgYMOpIQuObyA2FawwIVoKdJ22kpcdpUM3BH3lxLa', 'LEITOR'),
(7, 'Luciana Martins', 'lucianam', '$2a$12$49CoiBi9V2ELcUqpOQagm.KS6Zy3iOKPxvk9d3eOWBS798skDNtMW', 'BIBLIOTECARIO');

insert into leitor (id, usuario_id, telefone, endereco) values
(1, 2, '1111-1111', 'Rua A, 123'),
(2, 3, '2222-2222', 'Rua B, 456'),
(3, 4, '3333-3333', 'Rua C, 789'),
(4, 5, '4444-4444', 'Rua D, 101'),
(5, 6, '5555-5555', 'Rua E, 202');

insert into fornecedor (id, nome, cnpj, telefone) values
(1, 'Fornecedor A', '12345678910', '11112311111'),
(2, 'Fornecedor B', '123412378910', '11111643111'),
(3, 'Fornecedor C', '12345678123', '111153211111');

insert into livro (id, titulo, autor, editora, data_publicacao, genero, fornecedor_id, quantidade) values
(1, 'Java Básico', 'Autor 1', 'Editora ABC', '2020-01-10', 'Programação', 1, 5),
(2, 'C++ Avançado', 'Autor 2', 'Editora XYZ', '2019-05-15', 'Programação', 2, 3),
(3, 'Python para Iniciantes', 'Autor 3', 'Editora ABC', '2021-03-20', 'Programação', 1, 4),
(4, 'Banco de Dados MySQL', 'Autor 4', 'Editora LMN', '2018-11-10', 'Banco de Dados', 3, 2),
(5, 'Engenharia de Software', 'Autor 5', 'Editora XYZ', '2022-07-01', 'TI', 2, 6),
(6, 'Redes de Computadores', 'Autor 6', 'Editora LMN', '2017-09-25', 'TI', 3, 2);

insert into emprestimo (id, leitor_id, livro_id, data_emprestimo, data_devolucao) values
(1, 1, 1, '2025-09-15 10:00:00', '2025-09-22'),
(2, 2, 2, '2025-09-16 11:00:00', '2025-09-23'),
(3, 3, 3, '2025-09-17 09:30:00', '2025-09-24'),
(4, 1, 4, '2025-09-18 14:15:00', '2025-09-25');

insert into devolucao (id, leitor_id, livro_id, data_devolucao) values
(1, 1, 1, '2025-09-22'),
(2, 2, 2, '2025-09-23');