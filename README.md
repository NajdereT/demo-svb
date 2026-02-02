# LeaseACar API

**LeaseACar** is een REST API voor het beheren van klanten, auto’s en het berekenen van maandelijkse leaserates. De API biedt eenvoudige CRUD-functionaliteiten voor klanten en auto’s, en een endpoint om leaserates te berekenen.

## Functionaliteiten

### Customer management
- `POST /customer` – Maak een nieuwe klant aan
- `PUT /customer` – Update een bestaande klant (UUID in header)
- `DELETE /customer` – Verwijder een klant (UUID in header)

### Car management
- `POST /car` – Voeg een nieuwe auto toe
- `PUT /car` – Update een bestaande auto (UUID in header)
- `DELETE /car` – Verwijder een auto (UUID in header)

### Leaserate berekening
- `POST /leaserate` – Bereken de maandelijkse leaserate voor een auto. Vereiste parameters:
    - `mileage` (jaarlijkse kilometerstand in km)
    - `duration` (duur in maanden)
    - `interestRate` (%)
    - `nettPrice` (prijs van de auto)
 
**Formule voor de leaserate:**

((( mileage / 12 ) * duration ) / Nett price) + ((( Interest rate / 100 ) * Nett price) / 12 )

**functionaliteiten die nog niet geimplementeerd zijn:**
- Correcte JWT token Auth
- borker en lease comapny vershcillende recht op endpoints
- leaserate calculator neem niet de startdatum mee dus percentage moet handmatig
- security tests


## Starten van de service

- Zorg dat Docker en Docker Compose geïnstalleerd zijn.

- Open een terminal in de map waar docker-compose.yml staat of run het direct van de compose file.

- Start de services:
- ga naar http://localhost:8080/swagger-ui.html

- login met de juiste credentials 
- nu kan je de endpoints zien en benaderen

Tip als je dbeaver of een andere database management tool gebruikt kan je verbinding maken 
door deze url te gebruiken: jdbc:mysql://localhost:3306/leaseacar?useSSL=false&allowPublicKeyRetrieval=true

- username: root
- password: root


gemaakt door Najdere Joseph Terlien