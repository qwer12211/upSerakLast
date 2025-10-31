@echo off
echo Testing ImperialTunes API...
echo.

echo 1. Health Check:
curl -s http://localhost:8080/api/health
echo.
echo.

echo 2. Get Artists (first page):
curl -s "http://localhost:8080/api/artists?page=0&size=5"
echo.
echo.

echo 3. Get Tracks (first page):
curl -s "http://localhost:8080/api/tracks?page=0&size=5"
echo.
echo.

echo 4. Get Albums (first page):
curl -s "http://localhost:8080/api/albums?page=0&size=5"
echo.
echo.

echo 5. Get Genres (first page):
curl -s "http://localhost:8080/api/genres?page=0&size=5"
echo.
echo.

echo 6. Get Playlists (first page):
curl -s "http://localhost:8080/api/playlists?page=0&size=5"
echo.
echo.

echo 7. Search Tracks by title "test":
curl -s "http://localhost:8080/api/tracks/search?query=test&page=0&size=5"
echo.
echo.

echo 8. Search Artists by name "test":
curl -s "http://localhost:8080/api/artists/search?query=test&page=0&size=5"
echo.
echo.

echo API testing completed!
echo.
echo Swagger UI available at: http://localhost:8080/swagger-ui.html
echo API Docs available at: http://localhost:8080/api-docs
pause
