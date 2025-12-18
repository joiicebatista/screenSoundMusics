package br.com.jrbdeveng.screenSoundMusics.model;

public enum TipoDeArtista {
    SOLO("solo"),
    DUPLA("dupla"),
    BANDA("banda");

    private String tipoDeArtistaPt;

    TipoDeArtista(String tipoDeArtistaPt) {
        this.tipoDeArtistaPt = tipoDeArtistaPt;
    }

    public static TipoDeArtista fromPortugues(String text) {
        for (TipoDeArtista tipoDeArtista : TipoDeArtista.values()) {
            if (tipoDeArtista.tipoDeArtistaPt.equalsIgnoreCase(text)) {
                return tipoDeArtista;
            }
        }
        throw new IllegalArgumentException("Nenhuma categoria encontrada para a string fornecida: " + text);
    }
    }
