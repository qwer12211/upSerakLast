@echo off
echo Обновление HTML шаблонов под тематику бытовой техники...

REM Обновление папки types
echo Обновление types...
powershell -Command "(Get-Content 'src\main\resources\templates\types\list.html') -replace 'ImperialTunes', 'TechStore' -replace 'Жанры', 'Типы техники' -replace 'жанр', 'тип техники' -replace 'жанры', 'типы техники' -replace '🎭', '🔧' | Set-Content 'src\main\resources\templates\types\list.html'"

REM Обновление папки collections
echo Обновление collections...
powershell -Command "(Get-Content 'src\main\resources\templates\collections\list.html') -replace 'ImperialTunes', 'TechStore' -replace 'Плейлисты', 'Коллекции' -replace 'плейлист', 'коллекция' -replace 'плейлисты', 'коллекции' -replace '📋', '📦' | Set-Content 'src\main\resources\templates\collections\list.html'"

REM Обновление папки specifications
echo Обновление specifications...
powershell -Command "(Get-Content 'src\main\resources\templates\specifications\list.html') -replace 'ImperialTunes', 'TechStore' -replace 'Треки', 'Характеристики' -replace 'трек', 'характеристика' -replace 'треки', 'характеристики' -replace '🎵', '📋' | Set-Content 'src\main\resources\templates\specifications\list.html'"

echo Обновление завершено!
pause
