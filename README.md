# ArtworkFinal

Sydygaalieva Zhasmin COMCIF-25. 12.2026

This is my final project for the OOP course. It is a website for an art gallery, made with Spring Boot.

GitHub link: https://github.com/dreamovna/ArtworkFinal-OOP-Spring-Website.git

## What it does

A customer can see the artworks that are for sale, open the page of an artist, and send a request to buy a painting.

The admin can add, edit and delete artworks. The admin also looks at all requests and says yes (approve) or no (reject).

When a customer clicks Buy, the painting becomes Reserved. If the admin approves, it becomes Sold. If the admin rejects, it becomes Available again.

## Database

There are 4 tables: artists, artworks, users, requests.

One artist can have many artworks. Users and artworks are connected through the requests table.

## What I used

Java, Spring Boot, JdbcTemplate, Thymeleaf, H2 database, Maven.

## How to run

You need Java and Maven. Write this in the terminal:

.\mvnw spring-boot:run

Then open http://localhost:8080 in the browser.

The database is H2 and it lives in memory, so the data resets every time you restart the app. Tables are made from schema.sql and test data comes from data.sql.

## Test logins

This is only test data.

Admin: username - admin, password - admin123

Customer: username - customer, password - customer123

## Pages and endpoints

Login:
- GET /login
- POST /login
- GET /logout

Customer:
- GET /shop (all available artworks)
- GET /shop/artists/{id} (page of one artist)
- POST /shop/buy/{id} (send a request)
- GET /shop/requests (my requests)

Admin:
- GET /ui/artworks (list of artworks)
- GET /ui/artworks/new and POST /ui/artworks/save (add)
- GET /ui/artworks/edit/{id} and POST /ui/artworks/update/{id} (edit)
- GET /ui/artworks/delete/{id} (delete)
- GET /ui/requests (all requests)
- POST /ui/requests/approve/{id}
- POST /ui/requests/reject/{id}

REST API:
- GET /api/artworks
- GET /api/artworks/{id}
- POST /api/artworks
- PUT /api/artworks/{id}
- DELETE /api/artworks/{id}
- GET /api/artworks/status?status=Available
- GET /api/artworks/search?minPrice=5000