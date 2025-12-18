package br.com.jrbdeveng.screenSoundMusics.model;

import jakarta.persistence.*;

import java.time.Duration;

@Entity
@Table(name = "music")
public class Musica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @ManyToOne
    private Artista artista;

    public Musica(){}

    public Musica(String nomeMusica) {
        this.nome = nomeMusica;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Artista getNomeArtista() {
        return artista;
    }

    public void setNomeArtista(Artista nomeArtista) {
        this.artista = nomeArtista;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
