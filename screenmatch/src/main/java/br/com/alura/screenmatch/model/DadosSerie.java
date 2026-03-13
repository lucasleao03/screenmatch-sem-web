package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons")int totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}

//A diferença entre JsonAlias e JsonProperty é que o JsonAlias serve apenas para serialização, na hora de
// transformar em json, ele não usa Title e sim titulo, enquanto o Json Property é útil para serialiazação e
// desserialização de modo que na hora de transformar em json, ele usa o imdbVotes e não votos.