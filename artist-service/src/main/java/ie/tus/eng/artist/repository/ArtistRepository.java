package ie.tus.eng.artist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ie.tus.eng.artist.model.Artist;

public interface ArtistRepository extends JpaRepository<Artist, Long> {

}