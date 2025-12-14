# Start Infrastructure Services (Config, Eureka, Gateway)

function Start-Service {
    param (
        [string]$Path,
        [string]$Name,
        [int]$Port
    )
    Write-Host "Starting $Name on port $Port..." -ForegroundColor Cyan
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$Path'; mvn spring-boot:run"
    Start-Sleep -Seconds 10
}

$root = "c:\Users\nasse\OneDrive\Bureau\Gestion de Livraison"

# 1. Config Service
Start-Service -Path "$root\config-service" -Name "Config Service" -Port 8889

# 2. Eureka Server
Start-Service -Path "$root\eureka-server" -Name "Discovery Service (Eureka)" -Port 8761

# 3. Gateway Service
Start-Service -Path "$root\gateway-service" -Name "Gateway Service" -Port 8888

Write-Host "Infrastructure services are starting..." -ForegroundColor Green
Write-Host "Please wait for them to fully initialize before accessing the frontend." -ForegroundColor Yellow
