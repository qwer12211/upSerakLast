@echo off
echo Testing JWT Authentication...

echo.
echo 1. Testing login...
curl -X POST "http://localhost:8080/api/auth/login" ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"TON618OFF\",\"password\":\"1\"}" ^
  -o login_response.json

echo.
echo Login response:
type login_response.json

echo.
echo 2. Extracting token...
for /f "tokens=*" %%i in ('powershell -Command "(Get-Content login_response.json | ConvertFrom-Json).token"') do set TOKEN=%%i

echo Token: %TOKEN%

echo.
echo 3. Testing token validation...
curl -X POST "http://localhost:8080/api/auth/validate" ^
  -H "Authorization: Bearer %TOKEN%" ^
  -o validate_response.json

echo.
echo Validation response:
type validate_response.json

echo.
echo 4. Testing protected endpoint with token...
curl -X GET "http://localhost:8080/api/artists" ^
  -H "Authorization: Bearer %TOKEN%" ^
  -o artists_response.json

echo.
echo Artists response:
type artists_response.json

echo.
echo Test completed!
pause
