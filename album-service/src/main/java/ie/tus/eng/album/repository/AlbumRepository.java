package ie.tus.eng.album.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ie.tus.eng.album.model.Album;

public interface AlbumRepository extends JpaRepository<Album, Long> {

}