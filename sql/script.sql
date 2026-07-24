DROP DATABASE IF EXISTS spotify;
CREATE DATABASE spotify;
USE spotify;

SET FOREIGN_KEY_CHECKS = 0;

-- =========================================
-- TABLAS
-- =========================================

CREATE TABLE IDIOMA (
    IdIdioma CHAR(2) PRIMARY KEY,
    Descripcion VARCHAR(50) NOT NULL,
    CONSTRAINT chk_idioma_codigo CHECK (IdIdioma IN ('ES', 'EU', 'EN', 'FR', 'DE', 'CA', 'GA', 'AR'))
);

CREATE TABLE CLIENTE (
    IdCliente INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    Apellidos VARCHAR(100) NOT NULL,
    Usuario VARCHAR(50) NOT NULL UNIQUE,
    Contrasena VARCHAR(255) NOT NULL,
    FechaNacimiento DATE NOT NULL,
    FechaRegistro DATE NOT NULL,
    Tipo ENUM('FREE', 'PREMIUM') NOT NULL,
    IdIdioma CHAR(2) NOT NULL,
    CONSTRAINT fk_cliente_idioma FOREIGN KEY (IdIdioma) REFERENCES IDIOMA(IdIdioma)
    ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE ADMINISTRADOR (
    IdAdmin INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(50) NOT NULL,
    Usuario VARCHAR(50) NOT NULL UNIQUE,
    Contrasena VARCHAR(255) NOT NULL
);

CREATE TABLE PREMIUM (
    IdCliente INT PRIMARY KEY,
    FechaCaducidad DATE NOT NULL,
    CONSTRAINT fk_premium_cliente FOREIGN KEY (IdCliente) REFERENCES CLIENTE(IdCliente)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE ARTISTA (
    IdArtista CHAR(5) PRIMARY KEY,
    NombreArtistico VARCHAR(100) NOT NULL UNIQUE,
    Imagen LONGTEXT,
    Genero VARCHAR(50),
    Descripcion TEXT NOT NULL
);

CREATE TABLE MUSICO (
    IdMusico CHAR(5) PRIMARY KEY,
    Caracteristica ENUM('SOLISTA', 'GRUPO') NOT NULL,
    CONSTRAINT fk_musico_artista FOREIGN KEY (IdMusico) REFERENCES ARTISTA(IdArtista)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE PODCASTER (
    IdPodcaster CHAR(5) PRIMARY KEY,
    CONSTRAINT fk_podcaster_artista FOREIGN KEY (IdPodcaster) REFERENCES ARTISTA(IdArtista)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE ALBUM (
    IdAlbum CHAR(5) PRIMARY KEY,
    Titulo VARCHAR(100) NOT NULL,
    Anio YEAR NOT NULL,
    Genero VARCHAR(50) NOT NULL,
    Imagen LONGTEXT,
    IdMusico CHAR(5) NOT NULL,
    CONSTRAINT fk_album_musico FOREIGN KEY (IdMusico) REFERENCES MUSICO(IdMusico)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE AUDIO (
    IdAudio CHAR(5) PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL UNIQUE,
    Duracion DECIMAL(5,2) NOT NULL,
    Imagen LONGTEXT,
    Archivo LONGTEXT,
    Tipo ENUM('PODCAST', 'CANCION') NOT NULL,
    NReproducciones INT NOT NULL DEFAULT 0,
    CONSTRAINT chk_audio_duracion CHECK (Duracion > 0),
    CONSTRAINT chk_audio_reproducciones CHECK (NReproducciones >= 0)
);

CREATE TABLE CANCION (
    IdCancion CHAR(5) PRIMARY KEY,
    IdAlbum CHAR(5) NOT NULL,
    ArtistasInvitados TEXT,
    CONSTRAINT fk_cancion_audio FOREIGN KEY (IdCancion) REFERENCES AUDIO(IdAudio)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_cancion_album FOREIGN KEY (IdAlbum) REFERENCES ALBUM(IdAlbum)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE PODCAST (
    IdPodcast CHAR(5) PRIMARY KEY,
    Colaboradores INT NOT NULL,
    IdPodcaster CHAR(5) NOT NULL,
    CONSTRAINT fk_podcast_audio FOREIGN KEY (IdPodcast) REFERENCES AUDIO(IdAudio)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_podcast_podcaster FOREIGN KEY (IdPodcaster) REFERENCES PODCASTER(IdPodcaster)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT chk_podcast_colaboradores CHECK (Colaboradores >= 0)
);

CREATE TABLE PLAYLIST (
    IdPlaylist INT AUTO_INCREMENT PRIMARY KEY,
    Titulo VARCHAR(100) NOT NULL,
    FechaCreacion DATE NOT NULL,
    IdCliente INT NOT NULL,
    CONSTRAINT fk_playlist_cliente FOREIGN KEY (IdCliente) REFERENCES CLIENTE(IdCliente)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE PLAYLIST_CANCIONES (
    IdPlaylist INT NOT NULL,
    IdCancion CHAR(5) NOT NULL,
    FechaPlaylistCancion DATE NOT NULL,
    PRIMARY KEY (IdPlaylist, IdCancion),
    CONSTRAINT fk_playlist_canciones_playlist FOREIGN KEY (IdPlaylist) REFERENCES PLAYLIST(IdPlaylist)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_playlist_canciones_cancion FOREIGN KEY (IdCancion) REFERENCES CANCION(IdCancion)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE FAVORITOS (
    IdCliente INT NOT NULL,
    IdAudio CHAR(5) NOT NULL,
    PRIMARY KEY (IdCliente, IdAudio),
    CONSTRAINT fk_favoritos_cliente FOREIGN KEY (IdCliente) REFERENCES CLIENTE(IdCliente)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_favoritos_audio FOREIGN KEY (IdAudio) REFERENCES AUDIO(IdAudio)
    ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE REPRODUCCION (
    IdReproduccion INT AUTO_INCREMENT PRIMARY KEY,
    IdCliente INT NOT NULL,
    IdAudio CHAR(5) NOT NULL,
    FechaReproduccion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_reproduccion_cliente FOREIGN KEY (IdCliente) REFERENCES CLIENTE(IdCliente)
    ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_reproduccion_audio FOREIGN KEY (IdAudio) REFERENCES AUDIO(IdAudio)
    ON DELETE CASCADE ON UPDATE CASCADE
);

SET FOREIGN_KEY_CHECKS = 1;

-- =========================================
-- INSERTS
-- =========================================

INSERT INTO IDIOMA VALUES
('ES', 'Español'),
('EN', 'Inglés'),
('FR', 'Francés'),
('AR', 'Árabe');

INSERT INTO CLIENTE
(Nombre, Apellidos, Usuario, Contrasena, FechaNacimiento, FechaRegistro, Tipo, IdIdioma)
VALUES
('Juan', 'Garcia Lopez', 'juanfree', '1234', '2000-05-10', '2026-04-30', 'FREE', 'ES'),
('Laura', 'Martinez Ruiz', 'laurapremium', '1234', '1998-03-20', '2026-04-30', 'PREMIUM', 'ES'),
('Karim', 'Alaoui', 'karimmusic', '1234', '2003-07-15', '2026-05-10', 'FREE', 'FR'),
('Sara', 'Benali', 'sarapremium', '1234', '2001-11-08', '2026-05-10', 'PREMIUM', 'EN');

INSERT INTO ADMINISTRADOR (Nombre, Usuario, Contrasena)
VALUES ('Admin', 'admin', '1234');

INSERT INTO PREMIUM (IdCliente, FechaCaducidad) VALUES
(2, '2027-04-30'),
(4, '2027-05-10');

INSERT INTO ARTISTA VALUES
('A0001', 'Drake', 'Multimedia/ImagenesArtistas/dreake.jpg', 'Rap', 'Rapero canadiense'),
('A0002', 'The Weeknd', 'Multimedia/ImagenesArtistas/thewekend.jpg', 'Pop', 'Cantante canadiense'),
('A0003', 'Joe Rogan', 'Multimedia/ImagenesArtistas/JoeRoganPodcast.jpg', 'Podcast', 'Podcaster famoso'),
('A0004', 'Adele', 'Multimedia/ImagenesArtistas/adele.jpg', 'Pop', 'Cantante britanica famosa por Hello'),
('A0005', 'Jordi Wild', 'Multimedia/ImagenesArtistas/walpaperPodcast.jpg', 'Podcast', 'Podcaster español famoso');

INSERT INTO MUSICO VALUES
('A0001', 'SOLISTA'),
('A0002', 'SOLISTA'),
('A0004', 'SOLISTA');

INSERT INTO PODCASTER VALUES
('A0003'),
('A0005');

INSERT INTO ALBUM VALUES
('AL001', 'Scorpion', 2018, 'Rap', 'Multimedia/ImagenesArtistas/drakeAlbum.jpg', 'A0001'),
('AL002', 'After Hours', 2020, 'Pop', 'Multimedia/ImagenesArtistas/thewekendAlbum.jpg', 'A0002'),
('AL003', '25', 2015, 'Pop', 'Multimedia/ImagenesArtistas/adelAlbum.jpg', 'A0004');

INSERT INTO AUDIO VALUES
('AU001', 'Gods Plan', 3.18, NULL, 'Multimedia/canciones/cancion1.wav', 'CANCION', 4000),
('AU002', 'One Dance', 2.54, NULL, 'Multimedia/canciones/cancion2.wav', 'CANCION', 4500),
('AU003', 'Hotline Bling', 4.27, NULL, 'Multimedia/canciones/cancion1.wav', 'CANCION', 4800),
('AU004', 'Starboy', 3.50, NULL, 'Multimedia/canciones/cancion2.wav', 'CANCION', 5000),
('AU005', 'Blinding Lights', 3.20, NULL, 'Multimedia/canciones/cancion1.wav', 'CANCION', 6000),
('AU006', 'Save Your Tears', 3.35, NULL, 'Multimedia/canciones/cancion2.wav', 'CANCION', 7000),
('AU007', 'Hello', 4.55, NULL, 'Multimedia/canciones/cancion1.wav', 'CANCION', 1000),
('AU008', 'Easy On Me', 3.45, NULL, 'Multimedia/canciones/cancion2.wav', 'CANCION', 2000),
('AU009', 'Someone Like You', 4.20, NULL, 'Multimedia/canciones/cancion1.wav', 'CANCION', 3000),
('AU010', 'Joe Rogan Podcast #1', 60.00, 'Multimedia/ImagenesArtistas/JoeRoganPodcast.jpg', 'Multimedia/canciones/cancion1.wav', 'PODCAST', 300),
('AU011', 'The Wild Project #1', 50.00, 'Multimedia/ImagenesArtistas/walpaperPodcast.jpg', 'Multimedia/canciones/cancion2.wav', 'PODCAST', 250);

INSERT INTO CANCION VALUES
('AU001', 'AL001', NULL),
('AU002', 'AL001', NULL),
('AU003', 'AL001', NULL),
('AU004', 'AL002', NULL),
('AU005', 'AL002', NULL),
('AU006', 'AL002', NULL),
('AU007', 'AL003', NULL),
('AU008', 'AL003', NULL),
('AU009', 'AL003', NULL);

INSERT INTO PODCAST VALUES
('AU010', 2, 'A0003'),
('AU011', 1, 'A0005');

INSERT INTO PLAYLIST (Titulo, FechaCreacion, IdCliente) VALUES
('Mi Rap', '2026-05-10', 1),
('Pop Hits', '2026-05-10', 2);

INSERT INTO PLAYLIST_CANCIONES VALUES
(1, 'AU001', '2026-05-10'),
(1, 'AU002', '2026-05-10'),
(2, 'AU004', '2026-05-10'),
(2, 'AU005', '2026-05-10');

INSERT INTO FAVORITOS VALUES
(1, 'AU001'),
(1, 'AU004'),
(2, 'AU005'),
(2, 'AU007'),
(3, 'AU002'),
(4, 'AU008'),
(1, 'AU010'),
(2, 'AU011');

INSERT INTO REPRODUCCION (IdCliente, IdAudio) VALUES
(1, 'AU001'), (1, 'AU002'), (2, 'AU005'), (3, 'AU010'), (4, 'AU011');

-- =========================================
-- INDICES
-- =========================================

CREATE INDEX idx_cliente_usuario ON CLIENTE(Usuario);
CREATE INDEX idx_artista_nombre ON ARTISTA(NombreArtistico);
CREATE INDEX idx_artista_genero ON ARTISTA(Genero);
CREATE INDEX idx_album_titulo ON ALBUM(Titulo);
CREATE INDEX idx_audio_nombre ON AUDIO(Nombre);
CREATE INDEX idx_audio_tipo ON AUDIO(Tipo);
CREATE INDEX idx_playlist_cliente ON PLAYLIST(IdCliente);
CREATE INDEX idx_reproduccion_audio ON REPRODUCCION(IdAudio);
CREATE INDEX idx_reproduccion_fecha ON REPRODUCCION(FechaReproduccion);

-- =========================================
-- VIEWS ESTADISTICAS
-- =========================================

CREATE OR REPLACE VIEW vista_canciones_favoritas AS
SELECT 
    ar.NombreArtistico AS Musico,
    a.Nombre AS Cancion,
    COUNT(f.IdCliente) AS Likes
FROM FAVORITOS f
INNER JOIN AUDIO a ON f.IdAudio = a.IdAudio
INNER JOIN CANCION ca ON a.IdAudio = ca.IdCancion
INNER JOIN ALBUM al ON ca.IdAlbum = al.IdAlbum
INNER JOIN ARTISTA ar ON al.IdMusico = ar.IdArtista
GROUP BY ar.NombreArtistico, a.Nombre
ORDER BY Likes DESC;

CREATE OR REPLACE VIEW vista_podcasts_favoritos AS
SELECT
    ar.NombreArtistico AS Podcaster,
    a.Nombre AS Podcast,
    COUNT(f.IdCliente) AS Likes
FROM FAVORITOS f
INNER JOIN AUDIO a ON f.IdAudio = a.IdAudio
INNER JOIN PODCAST p ON a.IdAudio = p.IdPodcast
INNER JOIN ARTISTA ar ON p.IdPodcaster = ar.IdArtista
GROUP BY ar.NombreArtistico, a.Nombre
ORDER BY Likes DESC;

CREATE OR REPLACE VIEW vista_audios_mas_escuchados AS
SELECT
    COALESCE(ar_musico.NombreArtistico, ar_podcaster.NombreArtistico) AS Artista,
    a.Nombre AS Audio,
    a.Tipo,
    a.NReproducciones AS Reproducciones
FROM AUDIO a
LEFT JOIN CANCION ca ON a.IdAudio = ca.IdCancion
LEFT JOIN ALBUM al ON ca.IdAlbum = al.IdAlbum
LEFT JOIN ARTISTA ar_musico ON al.IdMusico = ar_musico.IdArtista
LEFT JOIN PODCAST p ON a.IdAudio = p.IdPodcast
LEFT JOIN ARTISTA ar_podcaster ON p.IdPodcaster = ar_podcaster.IdArtista
ORDER BY a.NReproducciones DESC;

CREATE OR REPLACE VIEW vista_playlist_favoritas AS
SELECT
    p.Titulo AS Playlist,
    c.Nombre AS Cliente,
    SUM(a.NReproducciones) AS TotalReproducciones
FROM PLAYLIST p
INNER JOIN CLIENTE c ON p.IdCliente = c.IdCliente
INNER JOIN PLAYLIST_CANCIONES pc ON p.IdPlaylist = pc.IdPlaylist
INNER JOIN AUDIO a ON pc.IdCancion = a.IdAudio
GROUP BY p.IdPlaylist, p.Titulo, c.Nombre
ORDER BY TotalReproducciones DESC;

-- =========================================
-- RUTINAS / PROCEDIMIENTOS CRUD BASICOS
-- =========================================

DELIMITER $$

CREATE PROCEDURE sp_registrar_reproduccion(
    IN p_IdCliente INT,
    IN p_IdAudio CHAR(5)
)
BEGIN
    INSERT INTO REPRODUCCION (IdCliente, IdAudio)
    VALUES (p_IdCliente, p_IdAudio);

    UPDATE AUDIO
    SET NReproducciones = NReproducciones + 1
    WHERE IdAudio = p_IdAudio;
END$$

CREATE PROCEDURE sp_insertar_artista(
    IN p_IdArtista CHAR(5),
    IN p_NombreArtistico VARCHAR(100),
    IN p_Imagen LONGTEXT,
    IN p_Genero VARCHAR(50),
    IN p_Descripcion TEXT
)
BEGIN
    INSERT INTO ARTISTA (IdArtista, NombreArtistico, Imagen, Genero, Descripcion)
    VALUES (p_IdArtista, p_NombreArtistico, p_Imagen, p_Genero, p_Descripcion);
END$$

CREATE PROCEDURE sp_modificar_artista(
    IN p_IdArtista CHAR(5),
    IN p_NombreArtistico VARCHAR(100),
    IN p_Imagen LONGTEXT,
    IN p_Genero VARCHAR(50),
    IN p_Descripcion TEXT
)
BEGIN
    UPDATE ARTISTA
    SET NombreArtistico = p_NombreArtistico,
        Imagen = p_Imagen,
        Genero = p_Genero,
        Descripcion = p_Descripcion
    WHERE IdArtista = p_IdArtista;
END$$

CREATE PROCEDURE sp_eliminar_artista(
    IN p_IdArtista CHAR(5)
)
BEGIN
    DELETE FROM ARTISTA WHERE IdArtista = p_IdArtista;
END$$

CREATE PROCEDURE sp_insertar_album(
    IN p_IdAlbum CHAR(5),
    IN p_Titulo VARCHAR(100),
    IN p_Anio YEAR,
    IN p_Genero VARCHAR(50),
    IN p_Imagen LONGTEXT,
    IN p_IdMusico CHAR(5)
)
BEGIN
    INSERT INTO ALBUM (IdAlbum, Titulo, Anio, Genero, Imagen, IdMusico)
    VALUES (p_IdAlbum, p_Titulo, p_Anio, p_Genero, p_Imagen, p_IdMusico);
END$$

CREATE PROCEDURE sp_modificar_album(
    IN p_IdAlbum CHAR(5),
    IN p_Titulo VARCHAR(100),
    IN p_Anio YEAR,
    IN p_Genero VARCHAR(50),
    IN p_Imagen LONGTEXT,
    IN p_IdMusico CHAR(5)
)
BEGIN
    UPDATE ALBUM
    SET Titulo = p_Titulo,
        Anio = p_Anio,
        Genero = p_Genero,
        Imagen = p_Imagen,
        IdMusico = p_IdMusico
    WHERE IdAlbum = p_IdAlbum;
END$$

CREATE PROCEDURE sp_eliminar_album(
    IN p_IdAlbum CHAR(5)
)
BEGIN
    DELETE FROM ALBUM WHERE IdAlbum = p_IdAlbum;
END$$

CREATE PROCEDURE sp_insertar_audio(
    IN p_IdAudio CHAR(5),
    IN p_Nombre VARCHAR(100),
    IN p_Duracion DECIMAL(5,2),
    IN p_Imagen LONGTEXT,
    IN p_Archivo LONGTEXT,
    IN p_Tipo ENUM('PODCAST', 'CANCION')
)
BEGIN
    INSERT INTO AUDIO (IdAudio, Nombre, Duracion, Imagen, Archivo, Tipo)
    VALUES (p_IdAudio, p_Nombre, p_Duracion, p_Imagen, p_Archivo, p_Tipo);
END$$

CREATE PROCEDURE sp_modificar_audio(
    IN p_IdAudio CHAR(5),
    IN p_Nombre VARCHAR(100),
    IN p_Duracion DECIMAL(5,2),
    IN p_Imagen LONGTEXT,
    IN p_Archivo LONGTEXT,
    IN p_Tipo ENUM('PODCAST', 'CANCION')
)
BEGIN
    UPDATE AUDIO
    SET Nombre = p_Nombre,
        Duracion = p_Duracion,
        Imagen = p_Imagen,
        Archivo = p_Archivo,
        Tipo = p_Tipo
    WHERE IdAudio = p_IdAudio;
END$$

CREATE PROCEDURE sp_eliminar_audio(
    IN p_IdAudio CHAR(5)
)
BEGIN
    DELETE FROM AUDIO WHERE IdAudio = p_IdAudio;
END$$

CREATE PROCEDURE sp_insertar_cancion(
    IN p_IdCancion CHAR(5),
    IN p_IdAlbum CHAR(5),
    IN p_ArtistasInvitados TEXT
)
BEGIN
    INSERT INTO CANCION (IdCancion, IdAlbum, ArtistasInvitados)
    VALUES (p_IdCancion, p_IdAlbum, p_ArtistasInvitados);
END$$

CREATE PROCEDURE sp_insertar_podcast(
    IN p_IdPodcast CHAR(5),
    IN p_Colaboradores INT,
    IN p_IdPodcaster CHAR(5)
)
BEGIN
    INSERT INTO PODCAST (IdPodcast, Colaboradores, IdPodcaster)
    VALUES (p_IdPodcast, p_Colaboradores, p_IdPodcaster);
END$$

-- EVENTO PREMIUM CADUCADO
CREATE EVENT IF NOT EXISTS evento_quitar_premium_caducado
ON SCHEDULE EVERY 1 DAY
DO
BEGIN
    UPDATE CLIENTE c
    INNER JOIN PREMIUM pr ON c.IdCliente = pr.IdCliente
    SET c.Tipo = 'FREE'
    WHERE pr.FechaCaducidad < CURDATE();

    DELETE pc
    FROM PLAYLIST_CANCIONES pc
    INNER JOIN PLAYLIST p ON pc.IdPlaylist = p.IdPlaylist
    INNER JOIN (
        SELECT IdPlaylist
        FROM (
            SELECT
                IdPlaylist,
                IdCliente,
                ROW_NUMBER() OVER (PARTITION BY IdCliente ORDER BY FechaCreacion ASC, IdPlaylist ASC) AS rn
            FROM PLAYLIST
            WHERE IdCliente IN (
                SELECT IdCliente FROM PREMIUM WHERE FechaCaducidad < CURDATE()
            )
        ) x
        WHERE x.rn > 3
    ) sobrantes ON pc.IdPlaylist = sobrantes.IdPlaylist;

    DELETE p
    FROM PLAYLIST p
    INNER JOIN (
        SELECT IdPlaylist
        FROM (
            SELECT
                IdPlaylist,
                IdCliente,
                ROW_NUMBER() OVER (PARTITION BY IdCliente ORDER BY FechaCreacion ASC, IdPlaylist ASC) AS rn
            FROM PLAYLIST
            WHERE IdCliente IN (
                SELECT IdCliente FROM PREMIUM WHERE FechaCaducidad < CURDATE()
            )
        ) x
        WHERE x.rn > 3
    ) sobrantes ON p.IdPlaylist = sobrantes.IdPlaylist;

    DELETE FROM PREMIUM
    WHERE FechaCaducidad < CURDATE();
END$$

DELIMITER ;
