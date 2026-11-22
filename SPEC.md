# SPEC: Katalogu i produkteve

## 1. Përshkrimi
Katalogu i produkteve është një aplikacion server-side për regjistrimin dhe organizimin e produkteve sipas kategorive. Ai u shërben përdoruesve të autorizuar që mirëmbajnë një katalog të vogël produktesh dhe stokun e tyre.

## 2. Rolet
- **USER:** shikon, krijon, ndryshon dhe fshin produkte e kategori.
- **ADMIN:** administron të njëjtat të dhëna dhe, në fazën 2, menaxhon qasjen e përdoruesve.
- Llogaritë e përdoruesve regjistrohen në PostgreSQL; rolet e veçanta dhe autorizimi sipas rolit nuk zbatohen ende.

## 3. Entitetet
- **Category:** `id` (Long, ID i gjeneruar); `name` (String, i detyrueshëm, 1–80 karaktere, `@NotBlank`, `@Size`); `description` (String, opsional, deri në 300 karaktere, `@Size`).
- **Product:** `id` (Long, ID i gjeneruar); `name` (String, i detyrueshëm, 1–120 karaktere, `@NotBlank`, `@Size`); `description` (String, opsional, deri në 500 karaktere, `@Size`); `price` (BigDecimal, i detyrueshëm, të paktën 0.01, `@NotNull`, `@DecimalMin`, `@Digits`); `stock` (Integer, i detyrueshëm, minimumi 0, `@NotNull`, `@Min`); `category` (Category, e detyrueshme, `@NotNull`).
- **RegisteredAccount:** `id` (Long, ID i gjeneruar); `username` (String, unik, 3–30 karaktere); `passwordHash` (String, hash BCrypt, nuk ruhet fjalëkalimi i lexueshëm).

## 4. Relacioni
Një **Category** ka shumë **Product**-e (`@OneToMany`), ndërsa çdo **Product** i përket një **Category**-je (`@ManyToOne`). Kjo e bën të mundur organizimin e katalogut dhe e pengon fshirjen e një kategorie që ende ka produkte të lidhura.

## 5. Faqet dhe URL-të
Në fazën 1 të gjitha faqet e aplikacionit kërkojnë hyrje; `/login` është publike. Veprimet e ruajtjes dhe fshirjes përdorin POST.

| URL | Metoda | Faqja/veprimi | Qasja |
|---|---|---|---|
| `/login` | GET, POST | Faqja e personalizuar e hyrjes / autentikimi nga PostgreSQL | Të gjithë |
| `/signup` | GET, POST | Forma e regjistrimit dhe ruajtja e llogarisë në PostgreSQL | Të gjithë |
| `/logout` | POST | Dalja nga llogaria | I kyçur |
| `/` | GET | Ridrejtim te lista e produkteve | I kyçur |
| `/products` | GET | Lista e produkteve | I kyçur |
| `/products/new` | GET | Forma e produktit të ri | I kyçur |
| `/products` | POST | Krijimi i produktit | I kyçur |
| `/products/{id}/edit` | GET | Forma e ndryshimit të produktit | I kyçur |
| `/products/{id}` | POST | Ruajtja e ndryshimeve të produktit | I kyçur |
| `/products/{id}/delete` | POST | Fshirja e produktit | I kyçur |
| `/categories` | GET | Lista e kategorive | I kyçur |
| `/categories/new` | GET | Forma e kategorisë së re | I kyçur |
| `/categories` | POST | Krijimi i kategorisë | I kyçur |
| `/categories/{id}/edit` | GET | Forma e ndryshimit të kategorisë | I kyçur |
| `/categories/{id}` | POST | Ruajtja e ndryshimeve të kategorisë | I kyçur |
| `/categories/{id}/delete` | POST | Fshirja e kategorisë | I kyçur |

## 6. Custom validator
Në fazën 2 do të shtohet `@PositivePrice`, i cili kontrollon që çmimi i produktit të jetë më i madh se zero. Mesazhi i validimit: **“Çmimi duhet të jetë më i madh se zero.”** Në fazën 1 ky kusht mbulohet nga `@DecimalMin`.

## 7. Kërkimi dhe REST
Në fazën 2 lista do të kërkohet sipas **emrit të produktit** dhe **kategorisë**. Endpoint-i i planifikuar është `GET /api/products`; ai kthen JSON me ID-në, emrin, përshkrimin, çmimin, stokun dhe emrin e kategorisë. Endpoint-in do ta thërrasë ndërfaqja e kërkimit. Kërkimi dhe REST nuk implementohen në fazën 1.

## 8. Ndarja e punës
**Fat Fejziu:** entitetet e katalogut, relacioni, repository-t, service-t dhe PostgreSQL/Docker (`fatfejziu/`). **Armend Krasniqi:** CRUD-i, controller-at, validimi dhe faqet Thymeleaf (`armendkrasniqi/`). **Enes Kaqandolli:** regjistrimi/login/logout-i, llogaritë në PostgreSQL, siguria dhe dokumentimi (`eneskaqandolli/`, `SPEC.md`, `AI-LOG.md`). Kjo është ndarja e planifikuar; secili anëtar duhet ta verifikojë, kuptojë dhe dokumentojë kontributin e vet real.

## 9. Jashtë fushës
Në fazën 1 nuk përfshihen rolet dhe autorizimi sipas tyre, custom validator-i, kërkimi, endpoint-et REST, API-ja publike, administrimi i llogarive të përdoruesve, Docker Compose, ngarkimi i fotografive apo integrimi me pagesa. Rolet, validator-i dhe kërkimi/REST-i përshkruhen më sipër për fazën 2.
