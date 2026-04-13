package ie.tus.eng.album.artist;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ArtistClient {

    private final WebClient webClient;

    public ArtistClient(@Value("${artist.service.url:http://localhost:8080}") String artistServiceUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(artistServiceUrl)
                .build();
    }

    public Artist getArtistById(Long artistId) {
        return webClient.get()
                .uri("/artists/{id}", artistId)
                .retrieve()
                .bodyToMono(Artist.class)
                .block();
    }
}