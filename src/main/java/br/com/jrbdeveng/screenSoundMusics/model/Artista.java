package br.com.jrbdeveng.screenSoundMusics.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "artist")
public class Artista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String nome;
    @Enumerated(EnumType.STRING)
    private TipoDeArtista tipoDeArtista;
    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Musica> musica = new ArrayList<>();

    public Artista(){}

    public Artista(Long id, String nome, Integer tempoDeCarreira, Musica musica, TipoDeArtista tipoDeArtista) {
        this.id = id;
        this.nome = nome;
        this.musica = Collections.singletonList(musica);
        this.tipoDeArtista = tipoDeArtista;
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

    public List<Musica> getMusica() {
        return musica;
    }

    public void setMusica(Musica musica) {
        this.musica = Collections.singletonList(musica);
    }

    public TipoDeArtista getTipoDeArtista() {
        return tipoDeArtista;
    }

    public void setTipoDeArtista(TipoDeArtista tipoDeArtista) {
        this.tipoDeArtista = tipoDeArtista;
    }

    @Override
    public String toString() {
        return "Artista{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipoDeArtista=" + tipoDeArtista +
                '}';
    }
}
