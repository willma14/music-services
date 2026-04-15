CREATE TABLE IF NOT EXISTS albums (
    album_id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    release_year INT NOT NULL,
    artist_id BIGINT NOT NULL,
    PRIMARY KEY (album_id)
);