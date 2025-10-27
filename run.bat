@echo off
chcp 65001 >nul
echo ========================================
echo   COFFEE SHOP - DECORATOR + STRATEGY
echo ========================================
echo.
echo Đang biên dịch dự án...
echo.

cd /d "%~dp0"

if not exist "bin" mkdir bin

javac -encoding UTF-8 -d bin src\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Biên dịch thành công!
    echo.
    echo ========================================
    echo   BẮT ĐẦU CHẠY CHƯƠNG TRÌNH
    echo ========================================
    echo.
    java -cp bin Main
) else (
    echo.
    echo Lỗi: Biên dịch thất bại!
    echo Vui lòng kiểm tra lại code.
)

echo.
echo ========================================
echo   CHƯƠNG TRÌNH ĐÃ KẾT THÚC
echo ========================================
echo.
pause
