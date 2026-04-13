package ie.tus.eng.album.model;

import jakarta.persistence.*;

@Entity
@Table(name = "albums")
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long albumId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int releaseYear;

    @Column(nullable = false)
    private Long artistId;

    public Album(Long albumId, String title, int releaseYear, Long artistId) {
        super();
        this.albumId = albumId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.artistId = artistId;
    }

    public Album() {
        super();
    }

    public Long getAlbumId() {
        return albumId;
    }

    public void setAlbumId(Long albumId) {
        this.albumId = albumId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Long getArtistId() {
        return artistId;
    }

    public void setArtistId(Long artistId) {
        this.artistId = artistId;
    }

    @Override
    public String toString() {
        return "Album [albumId=" + albumId + ", title=" + title + ", releaseYear=" + releaseYear + ", artistId=" + artistId + "]";
    }
}