package ie.tus.eng.artist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("ie.tus.eng.artist.model")
public class ArtistServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ArtistServiceApplication.class, args);
    }
}