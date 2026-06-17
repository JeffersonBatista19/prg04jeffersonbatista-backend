package com.jefferson.prg04.repository;

import com.jefferson.prg04.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author Jefferson Batista
 * Repository de Usuario — é o arquivista que acessa o banco de dados.
 * Ao estender JpaRepository, ganhamos os métodos de busca,
 * save, delete e update de graça, sem precisar escrever SQL!
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // O JpaRepository já nos dá: findAll(), save(), deleteById(), findById()
    // Podemos adicionar buscas customizadas aqui no futuro
    // Exemplo: buscar usuário pelo login
    // List<Usuario> findByLogin(String login);

}