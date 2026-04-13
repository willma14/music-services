package ie.tus.eng.album.artist;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"albumId", "title", "releaseYear", "artistId", "artistName", "artistGenre", "artistCountry"})
public class AlbumResponse {

    private Long albumId;
    private String title;
    private int releaseYear;
    private Long artistId;
    private String artistName;
    private String artistGenre;
    private String artistCountry;

    public AlbumResponse(Long albumId, String title, int releaseYear, Long artistId,
                         String artistName, String artistGenre, String artistCountry) {
        super();
        this.albumId = albumId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.artistId = artistId;
        this.artistName = artistName;
        this.artistGenre = artistGenre;
        this.artistCountry = artistCountry;
    }

    public AlbumResponse() {
        super();
    }

    public Long getAlbumId() { return albumId; }
    public void setAlbumId(Long albumId) { this.albumId = albumId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public Long getArtistId() { return artistId; }
    public void setArtistId(Long artistId) { this.artistId = artistId; }
    public String getArtistName() { return artistName; }
    public void setArtistName(String artistName) { this.artistName = artistName; }
    public String getArtistGenre() { return artistGenre; }
    public void setArtistGenre(String artistGenre) { this.artistGenre = artistGenre; }
    public String getArtistCountry() { return artistCountry; }
    public void setArtistCountry(String artistCountry) { this.artistCountry = artistCountry; }

    @Override
    public String toString() {
        return "AlbumResponse [albumId=" + albumId + ", title=" + title + ", releaseYear=" + releaseYear
                + ", artistId=" + artistId + ", artistName=" + artistName + ", artistGenre=" + artistGenre
                + ", artistCountry=" + artistCountry + "]";
    }
}