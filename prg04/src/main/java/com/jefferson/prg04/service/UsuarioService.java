package com.jefferson.prg04.service;

import com.jefferson.prg04.model.Usuario;
import com.jefferson.prg04.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

/**
 * @author Jefferson Batista
 * Service de Usuario — aqui ficam as regras de negócio.
 * É o mago que valida tudo antes de salvar no banco.
 * O Controller chama o Service, o Service chama o Repository.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // O Spring injeta o repository automaticamente pelo construtor
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Retorna todos os usuários cadastrados no banco.
     */
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    /**
     * Busca um único usuário pelo ID.
     * Retorna Optional vazio se não encontrado — o Controller decide o que fazer.
     */
    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    /**
     * Salva um novo usuário no banco.
     * Regra: não permite salvar usuário sem nome ou email.
     */
    public Usuario save(Usuario usuario) {
        if (usuario == null) {
            throw new RuntimeException("Usuário não pode ser nulo.");
        }
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new RuntimeException("O nome do usuário é obrigatório.");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new RuntimeException("O email do usuário é obrigatório.");
        }
        // Todo novo usuário começa no nível 1 com 0 XP
        usuario.setNivel(1);
        usuario.setXp(0);
        return usuarioRepository.save(usuario);
    }

    /**
     * Atualiza os dados de um usuário existente.
     */
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getId() == null) {
            throw new RuntimeException("Usuário inválido para atualização.");
        }
        return usuarioRepository.save(usuario);
    }

    /**
     * Deleta um usuário pelo ID.
     */
    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }
}