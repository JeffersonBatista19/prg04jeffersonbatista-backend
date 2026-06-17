package com.jefferson.prg04.model;

import jakarta.persistence.*;

/**
 * @author Jefferson Batista
 * Entidade Usuario — representa um jogador do sistema de gamificação.
 * Essa classe é mapeada como uma tabela no banco de dados.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private String email;
    private String login;
    private String status;

    // Nível e XP do jogador — já pensando na gamificação!
    private Integer nivel;
    private Integer xp;

    // Construtores
    public Usuario() {}

    public Usuario(String nome, String email, String login, String status) {
        this.nome = nome;
        this.email = email;
        this.login = login;
        this.status = status;
        this.nivel = 1;
        this.xp = 0;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }

    public Integer getXp() { return xp; }
    public void setXp(Integer xp) { this.xp = xp; }
}
