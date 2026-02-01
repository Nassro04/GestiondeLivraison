$ErrorActionPreference = "Stop"

Write-Host "🚀 Starting Enviromment with Kafka..." -ForegroundColor Cyan

# 1. Start Kafka (Docker)
Write-Host "1️⃣  Starting Kafka..."
docker-compose up -d
if ($?) { Write-Host "✅ Kafka started." -ForegroundColor Green } else { Write-Host "❌ Failed to start Kafka. Is Docker running?" -ForegroundColor Red; exit }

# Wait for Kafka to be ready
Write-Host "   Waiting 10s for Kafka to warm up..."
Start-Sleep -Seconds 10

# 2. Start Eureka
Write-Host "2️⃣  Starting Eureka Server..."
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'eureka-server'; mvn spring-boot:run"
Start-Sleep -Seconds 10

# 3. Start Gateway
Write-Host "3️⃣  Starting Gateway..."
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'gateway-service'; mvn spring-boot:run"

# 4. Start Core Services
Write-Host "4️⃣  Starting Core Services..."
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'orders-service'; mvn spring-boot:run"
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'deliveries-service'; mvn spring-boot:run"
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'tracking-service'; mvn spring-boot:run"

Write-Host "✅ All services launched!" -ForegroundColor Green
Write-Host "   - Eureka: http://localhost:8761"
Write-Host "   - Gateway: http://localhost:8888" (Verify port)
