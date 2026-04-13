package ie.tus.eng.album.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ie.tus.eng.album.artist.Artist;
import ie.tus.eng.album.artist.ArtistClient;
import ie.tus.eng.album.artist.AlbumResponse;
import ie.tus.eng.album.model.Album;
import ie.tus.eng.album.repository.AlbumRepository;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    private final AlbumRepository repository;
    private final ArtistClient artistClient;

    public AlbumController(AlbumRepository repository, ArtistClient artistClient) {
        this.repository = repository;
        this.artistClient = artistClient;
    }

    @GetMapping
    public List<Album> retrieveAllAlbums() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumResponse> retrieveOneAlbum(@PathVariable long id) {
        Optional<Album> album = repository.findById(id);

        if (album.isEmpty()) {
            System.out.println("Album not found in database");
            return ResponseEntity.notFound().build();
        } else {
            Album a = album.get();
            Artist artist = artistClient.getArtistById(a.getArtistId());
            AlbumResponse response = new AlbumResponse(
                    a.getAlbumId(), a.getTitle(), a.getReleaseYear(), a.getArtistId(),
                    artist.getName(), artist.getGenre(), artist.getCountry()
            );
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping
    public Album addAlbum(@RequestBody Album album) {
        return repository.save(album);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Album> updateAlbum(@PathVariable long id, @RequestBody Album album) {
        Optional<Album> existingAlbum = repository.findById(id);

        if (existingAlbum.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            album.setAlbumId(id);
            return ResponseEntity.ok(repository.save(album));
        }
    }
}