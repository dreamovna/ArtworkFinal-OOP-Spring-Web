INSERT INTO artists (name, country) VALUES
('Vincent van Gogh', 'Netherlands'),
('Leonardo da Vinci', 'Italy'),
('Claude Monet', 'France'),
('Frida Kahlo', 'Mexico'),
('Pablo Picasso', 'Spain');

INSERT INTO artworks (title, artist_id, price, status) VALUES
('Starry Night', 1, 5000, 'Available'),
('Sunflowers', 1, 4500, 'Available'),
('Mona Lisa', 2, 8000, 'Available'),
('The Last Supper', 2, 7500, 'Available'),
('Water Lilies', 3, 4800, 'Available'),
('Impression, Sunrise', 3, 4200, 'Available'),
('The Two Fridas', 4, 5600, 'Available'),
('Self-Portrait with Thorn Necklace', 4, 5100, 'Available'),
('Guernica', 5, 9000, 'Available'),
('The Weeping Woman', 5, 6500, 'Available');

INSERT INTO users (username, password, role) VALUES
('admin', 'admin123', 'ADMIN'),
('customer', 'customer123', 'CUSTOMER');