# Vazhdimi i projektit në sesion tjetër

Lexoje këtë skedar dhe pastaj `AGENTS.md`, `README.md`, `SPEC.md` dhe `AI-LOG.md` para se të vazhdosh.

## Projekti
- Folderi: `C:\Users\PULSE Electronics\OneDrive\Desktop\Projekti_Final_Fat_Fejziu_ZhvillimiIUebit_JAVA`
- Java 25, Spring Boot 4.1.2, Maven, Spring MVC/Thymeleaf, Spring Security, JPA, PostgreSQL.
- Anëtarët: Fat Fejziu, Armend Krasniqi, Enes Kaqandolli.
- Ndarja e paketave: `fatfejziu` (modeli dhe shtresat e të dhënave), `armendkrasniqi` (CRUD/ndërfaqja), `eneskaqandolli` (llogaritë/siguria).
- Projekti aktual nuk ka folder `.git`; mos pretendo se ka repo ose se është bërë push.

## Kërkesa e përdoruesit
- Mos fshi ose ndrysho asnjë rresht të kodit pa leje të qartë.
- Përgjigju shkurt dhe qartë, në shqip.
- Nëse kërkohet punë e re, inspekto skedarët aktualë para veprimit.
- Udhëzimi i kursit ndalon gjenerimin e testeve me AI.

## Gjendja e fundit e verifikuar (2026-11-20)
- Projekti gjendet në OneDrive Desktop; kjo ishte kopja e vetme e gjetur në vendndodhjet e kontrolluara.
- Kodi burimor nuk u ndryshua gjatë inspektimit dhe nisjes së fundit.
- Build-i Maven kaloi me JDK 25 dhe `-DskipTests`.
- Docker Desktop dhe kontejneri `katalog-produktesh-db` u nisën; PostgreSQL përdor portin `5433`.
- Aplikacioni u nis dhe u verifikua në `http://localhost:8080/login`; login-i demo dhe faqja e produkteve punuan.
- Pa `.git`, nuk mund të krahasohen ndryshimet me një commit ose të rikthehen skedarë nga Git.

## Nisja
1. Nise Docker Desktop dhe sigurohu që Docker Engine është gati.
2. Në PowerShell, nga folderi i projektit, përdor JDK-në e instaluar:

```powershell
$env:JAVA_HOME = Join-Path $env:LOCALAPPDATA 'Programs\Eclipse Adoptium\jdk-25.0.5+8'
$env:Path = (Join-Path $env:JAVA_HOME 'bin') + ';' + $env:Path
docker start katalog-produktesh-db
.\mvnw.cmd spring-boot:run
```

3. Hape `http://localhost:8080/login`. Për kredencialet demo dhe konfigurimin e databazës, shiko `README.md` dhe `src/main/resources/application.properties`.
