package ie.tus.eng.artist.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ie.tus.eng.artist.model.Artist;
import ie.tus.eng.artist.repository.ArtistRepository;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistRepository repository;

    public ArtistController(ArtistRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Artist> retrieveAllArtists() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artist> retrieveOneArtist(@PathVariable long id) {
        Optional<Artist> artist = repository.findById(id);

        if (artist.isEmpty()) {
            System.out.println("Artist not found in database");
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(artist.get());
        }
    }

    @PostMapping
    public Artist addArtist(@RequestBody Artist artist) {
        return repository.save(artist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artist> updateArtist(@PathVariable long id, @RequestBody Artist artist) {
        Optional<Artist> existingArtist = repository.findById(id);

        if (existingArtist.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            artist.setArtistId(id);
            return ResponseEntity.ok(repository.save(artist));
        }
    }
}