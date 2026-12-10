Write-Host "1. Liste des candidats"
curl.exe http://localhost:8081/candidats

Write-Host "`n2. Reservation OK (attendu : 200)"
curl.exe -i -X POST "http://localhost:8082/api/reservations?studentId=1&startDate=2026-10-10&endDate=2026-10-20"

Write-Host "`n3. Candidat introuvable (attendu : 404)"
curl.exe -i -X POST "http://localhost:8082/api/reservations?studentId=99&startDate=2026-10-10&endDate=2026-10-20"

Write-Host "`n4. Liste des reservations"
curl.exe http://localhost:8082/api/reservations