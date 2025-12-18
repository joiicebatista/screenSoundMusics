package br.com.jrbdeveng.screenSoundMusics.repository;

import br.com.jrbdeveng.screenSoundMusics.model.Artista;
import br.com.jrbdeveng.screenSoundMusics.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    Optional<Artista> findByNomeContainingIgnoreCase(String artistaDaMusica);

    @Query("SELECT m FROM Artista a JOIN a.musica m WHERE a.nome ILIKE %:nomeArtista%")
    List<Musica> buscarMusicaPorArtista(String nomeArtista);
}
