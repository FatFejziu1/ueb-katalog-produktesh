# AI-LOG

### 2026-11-18, SPEC dhe implementimi i fazës 1, Fat Fejziu

- **Pyetja:** Ndërto projektin e fazës 1 për katalog produktesh me Spring Boot, Thymeleaf, Spring Security, JPA, PostgreSQL në Docker, entitete me relacion, CRUD, validim dhe login; dokumento fazën 2 dhe përgatite për IntelliJ.
- **Përgjigjja:** U krijua skeleti Maven dhe u propozuan entitetet `Category`/`Product`, CRUD-i server-side, validimi, login-i, faqet e përbashkëta, SPEC-i dhe udhëzimet lokale.
- **Çka bëmë:** U përfshinë kërkesat e fazës 1 dhe vetëm u dokumentuan rolet e ndara, custom validator-i, kërkimi dhe REST-i për fazën 2. U ruajtën emrat e anëtarëve; kontributet e tyre u shënuan si të pakonfirmuara. Nuk u bë push në GitHub.
- **Si e verifikuam:** U gjenerua projekti nga Spring Initializr me Spring Boot 4.1.2 dhe Java 25. Aplikacioni u nis me JDK 25 kundër PostgreSQL 17 në Docker (porti 5433); login-i dhe lista me të dhëna shembull u kontrolluan lokalisht. Testet nuk përfshihen, në përputhje me udhëzimin e kursit që testet të mos krijohen me AI.

### 2026-11-18, Rishikimi i SPEC.md, Fat Fejziu

- **Pyetja:** Rishiko spec-in sipas promptit të kursit: gjej kërkesa që mungojnë, fusha/URL të paqarta, relacion të gabuar ose fushë shumë të madhe; përgjigju në shqip dhe pa kod.
- **Përgjigjja:** Rishikimi kërkon të qartësohen tipet dhe kufijtë e fushave, URL-të/metodat dhe qasja, relacioni, kërkimi dhe endpoint-i REST, mesazhi i validator-it, si dhe veçoritë e lëna jashtë.
- **Çka bëmë:** SPEC.md përcakton fushat me validim, relacionin, URL-të, metodat dhe qasjen; ndan qartë fazën 1 nga faza 2 dhe liston dy kriteret e kërkimit e JSON-in e planifikuar.
- **Si e verifikuam:** U krahasuan nëntë titujt dhe renditja e SPEC.md me skeletin e kërkuar, si dhe u kontrollua përputhja e emrave `Category`/`Product` me modelin e kodit.

### 2026-11-18, Ndarja e kodit në foldera sipas anëtarëve, Fat Fejziu

- **Pyetja:** Ndaje klasat dhe faqet në foldera me emrat Fat Fejziu, Armend Krasniqi dhe Enes Kaqandolli, duke i lidhur që aplikacioni të vazhdojë të funksionojë.
- **Përgjigjja:** Klasat u vendosën në paketa nën paketën kryesore të aplikacionit; controller-at, template-t dhe konfigurimi u përditësuan sipas emrave të view-ve dhe import-eve të reja.
- **Çka bëmë:** `fatfejziu` mban modelin dhe shtresat e të dhënave, `armendkrasniqi` CRUD-in dhe ndërfaqen, `eneskaqandolli` login-in dhe sigurinë. U ruajtën emrat dhe struktura e kërkuar e SPEC.md/AI-LOG.md.
- **Si e verifikuam:** Maven build-i kaloi; aplikacioni u nis me PostgreSQL në Docker dhe u hapën lokalisht login-i, lista e produkteve dhe lista e kategorive pas hyrjes.

### 2026-11-19, Regjistrimi dhe login-i nga databaza, Fat Fejziu

- **Pyetja:** Shto në login lidhjen për krijim llogarie, në signup lidhjen për hyrje, dhe ruaj llogaritë e reja në databazën ekzistuese.
- **Përgjigjja:** U shtuan forma e regjistrimit me validim, ruajtja e llogarisë në PostgreSQL dhe autentikimi me hash BCrypt.
- **Çka bëmë:** Regjistrimi përdor të njëjtën databazë PostgreSQL; kredencialet ruhen të hash-uara. Llogaria `student` ruhet si llogari demo për të ruajtur demonstrimin.
- **Si e verifikuam:** Build-i Maven kaloi; testimi manual krijoi një llogari verifikimi, konfirmoi hash-in BCrypt dhe u kyç me të. Llogaria e përkohshme e verifikimit u hoq pas provës.
