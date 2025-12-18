package br.com.jrbdeveng.screenSoundMusics.principal;

import br.com.jrbdeveng.screenSoundMusics.model.Artista;
import br.com.jrbdeveng.screenSoundMusics.model.Musica;
import br.com.jrbdeveng.screenSoundMusics.model.TipoDeArtista;
import br.com.jrbdeveng.screenSoundMusics.repository.ArtistaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private ArtistaRepository repositorio;

    public Principal(ArtistaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {

            var menu = """
                    ****** Screen sound music *******
                    Escolha a opção:
                    1 - Cadastrar artistas
                    2 - Cadastrar músicas 
                    3 - Listar músicas 
                    4 - Buscar músicas por artistas
                    0 - Sair
                    """;
            System.out.println(menu);
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarArtista();
                    break;
                case 2:
                    cadastrarMusica();
                    break;
                case 3:
                    listarMusicas();
                    break;
                case 4:
                    buscarMusicasPorArtista();
                    break;
                case 0:
                    break;
                default:
                    break;
            }
        }

    }

    private void buscarMusicasPorArtista() {
        System.out.println("Digite o nome do artista que deseja ver as músicas");
        var nomeArtista = scanner.nextLine();
        List<Musica> musicas = repositorio.buscarMusicaPorArtista(nomeArtista);
        musicas.forEach(System.out::println);
    }

    private void listarMusicas() {
        List<Artista> artistas = repositorio.findAll();
        artistas.forEach(a -> a.getMusica().forEach(System.out::println));
    }

    private void cadastrarArtista() {
        var outroArtista = "s";

        while (outroArtista.equalsIgnoreCase("s")) {
            Artista artista = new Artista();
            System.out.println("Informe o nome desse artista");
            var nomeArtista = scanner.nextLine();
            artista.setNome(nomeArtista);
            System.out.println("Informe o tipo desse artista(solo, dupla, banda)");
            var tipoArtista = scanner.nextLine();
            TipoDeArtista tipoDeArtista = TipoDeArtista.fromPortugues(tipoArtista);
            artista.setTipoDeArtista(tipoDeArtista);
            repositorio.save(artista);
            System.out.println("Cadastrar outro artista?(S/N)");
            outroArtista = scanner.nextLine();
        }
    }

    private void cadastrarMusica() {
        System.out.println("Informe o artista dessa música: ");
        var artistaDaMusica = scanner.nextLine();
        Optional<Artista> artista = repositorio.findByNomeContainingIgnoreCase(artistaDaMusica);

        if (artista.isPresent()) {
            System.out.println("Informe o nome da música:");
            var nomeMusica = scanner.nextLine();
            Musica musica = new Musica(nomeMusica);
            musica.setNomeArtista(artista.get());
            artista.get().getMusica().add(musica);
            repositorio.save(artista.get());
        } else {
            System.out.println("Artista não encontrado, é necessário cadastrar!");
        }

    }
}
