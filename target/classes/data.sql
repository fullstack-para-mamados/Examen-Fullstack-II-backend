CREATE TABLE IF NOT EXISTS carga_inicial (version INTEGER PRIMARY KEY);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 1,'Monster Hunter Wilds',43000,'Videojuego','/img/monster-wilds.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 2,'Fire Emblem Fortune Weaves',43000,'Videojuego','/img/fire-emblem.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 3,'Arknights: Endfield Oroberyl',3000,'Videojuego','/img/arknights.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 4,'Clair Obscur: Expedition 33',33000,'Videojuego','/img/expedition-33.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 5,'Elden Ring',39000,'Videojuego','/img/elden-ring.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT INTO producto (id,nombre,precio,categoria,imagen) SELECT 6,'The Legend of Zelda Ocarina of time',60000,'Videojuego','/img/zelda.jpg' WHERE NOT EXISTS (SELECT 1 FROM carga_inicial WHERE version=1);
INSERT OR IGNORE INTO carga_inicial VALUES (1);
