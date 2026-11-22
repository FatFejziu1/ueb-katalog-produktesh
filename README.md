# Katalogu i produkteve

Aplikacion mësimor server-side me Java 25, Spring Boot 4.1.2, Spring MVC, Thymeleaf, Spring Security, Spring Data JPA dhe PostgreSQL.

## Hapja në IntelliJ IDEA
1. Hap IntelliJ IDEA dhe zgjidh **File → Open**.
2. Zgjidh këtë folder, `Projekti_Final_Fat_Fejziu_ZhvillimiIUebit_JAVA`.
3. Kur të kërkohet, zgjidh JDK 25 (Eclipse Temurin) si Project SDK dhe importo projektin Maven nga `pom.xml`. Në këtë kompjuter JDK-ja u instalua te `%LOCALAPPDATA%\Programs\Eclipse Adoptium\jdk-25.0.5+8`.
4. Sigurohu që Maven Wrapper-i të shkarkohet dhe IntelliJ t'i sinkronizojë dependency-t.

## Nisja e PostgreSQL në Docker
Nise Docker Desktop dhe prit derisa Docker Engine të jetë gati. Në PowerShell, ekzekutoje një herë:

```powershell
docker run --name katalog-produktesh-db --env POSTGRES_DB=katalog_produktesh --env POSTGRES_USER=katalog_user --env POSTGRES_PASSWORD=katalog_pass --publish 5433:5432 --volume katalog-produktesh-data:/var/lib/postgresql/data --detach postgres:17-alpine
```

Në nisjet pasuese:

```powershell
docker start katalog-produktesh-db
```

Aplikacioni lidhet te `localhost:5433`. Kredencialet e mësipërme janë vetëm për databazën lokale të demonstrimit.

## Nisja e aplikacionit
Me JDK 25 dhe Docker-in aktiv, nga terminali i IntelliJ:

```powershell
.\mvnw.cmd spring-boot:run
```

Hape `http://localhost:8080`. Mund të krijosh llogari nga faqja **Krijo llogari**; llogaria ruhet në PostgreSQL dhe fjalëkalimi ruhet i hash-uar. Për demonstrim ekziston edhe llogaria `student` me fjalëkalimin `produkte123`.

Kategoritë dhe produktet fillestare shtohen automatikisht vetëm kur databaza nuk ka kategori.

## Fusha e projektit
Kërkesat dhe planifikimi për fazën 1 dhe fazën 2 janë në [SPEC.md](SPEC.md). Përdorimi i AI-së dokumentohet në [AI-LOG.md](AI-LOG.md).

## Ndarja e folderave
- `src/main/java/al/edu/cacttus/katalogproduktesh/fatfejziu/`: entitetet, relacioni, repository-t, service-t dhe të dhënat shembull.
- `src/main/java/al/edu/cacttus/katalogproduktesh/armendkrasniqi/`: controller-at dhe format e CRUD-it.
- `src/main/resources/templates/armendkrasniqi/` dhe `src/main/resources/static/armendkrasniqi/`: faqet, layout-i, fragmentet dhe stilet e ndërfaqes.
- `src/main/java/al/edu/cacttus/katalogproduktesh/eneskaqandolli/`: login/logout dhe konfigurimi i sigurisë.
- `src/main/resources/templates/eneskaqandolli/`: faqet e login-it dhe regjistrimit.

Klasa kryesore mbetet te paketa bazë; Spring Boot skanon automatikisht paketat e tre anëtarëve poshtë saj.
