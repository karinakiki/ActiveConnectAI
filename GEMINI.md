# ActiveConnect - Gemini CLI

Acest fisier configureaza contextul pentru Gemini CLI cand lucreaza la proiectul ActiveConnect.

## Cerinte

- Windows 10/11
- Node.js 20 sau mai nou
- npm 10 sau mai nou
- Git

Verifica instalarea:

```powershell
node --version
npm --version
git --version
```

## Instalare Gemini CLI

Instaleaza Gemini CLI global:

```powershell
npm install -g @google/gemini-cli
```

Verifica instalarea:

```powershell
gemini --version
```

Porneste Gemini CLI in radacina proiectului:

```powershell
cd "C:\Users\Gigabyte\Desktop\proiect nicu\ActiveConnectAI"
gemini
```

Pentru a rula o singura comanda:

```powershell
gemini "Analizeaza proiectul ActiveConnect"
```

La prima pornire, Gemini CLI va cere autentificarea folosind contul Google. Alegerea autentificarii se face direct in terminal.

## Variabile de mediu

Daca folosesti o cheie API Google AI Studio, creeaza in radacina proiectului un fisier `.env.local`:

```text
GEMINI_API_KEY=cheia-ta-api
```

Nu adauga cheia reala in acest fisier Markdown, in proiect sau in commit-uri.

In PowerShell, variabila poate fi setata temporar pentru sesiunea curenta:

```powershell
$env:GEMINI_API_KEY="cheia-ta-api"
```

Pentru Windows permanent pentru utilizatorul curent:

```powershell
[Environment]::SetEnvironmentVariable("GEMINI_API_KEY", "cheia-ta-api", "User")
```

Dupa setarea permanenta, inchide si redeschide terminalul.

## Comenzi utile

Actualizare:

```powershell
npm update -g @google/gemini-cli
```

Dezinstalare:

```powershell
npm uninstall -g @google/gemini-cli
```

Ajutor:

```powershell
gemini --help
```

## Structura proiectului

```text
ActiveConnectAI/
├── GEMINI.md
├── README.md
├── backendActiveConnectAI/
└── frontendActiveConnectAI/
```

Backendul este in `backendActiveConnectAI/`. Este dezvoltat cu Java, Spring Boot, MySQL, Spring Security, WebSocket si Spring AI pentru Ollama.

Frontendul va fi dezvoltat in `frontendActiveConnectAI/` cu React Native Expo, TypeScript si Expo Router.

## Contextul produsului

ActiveConnect ajuta utilizatorii sa gaseasca, sa organizeze si sa participe la activitati sportive in grup.

Prioritatile MVP sunt:

1. autentificare;
2. descoperire evenimente;
3. harta evenimentelor;
4. detalii eveniment;
5. inscriere si anulare;
6. lista participantilor;
7. crearea evenimentelor;
8. grupuri;
9. chat;
10. notificari;
11. antrenor AI.

Pentru pilot nu se prioritizeaza clasamentele, trackingul detaliat sau dashboardurile complexe.

## Situatia backendului

Backendul are momentan:

- inregistrarea utilizatorilor;
- criptarea parolei cu BCrypt;
- trimiterea codului de verificare prin email;
- trimiterea emailurilor printr-o implementare partiala;
- endpoint-ul AI pentru crearea evenimentelor;
- entitati JPA pentru utilizatori si evenimente;
- salvarea evenimentelor la nivel de serviciu;
- cautarea utilizatorilor si evenimentelor.

Backendul nu are momentan:

- login functional;
- JWT;
- refresh token;
- OAuth Google sau Microsoft;
- resetarea parolei;
- verificarea siguranta a emailului;
- CRUD complet REST pentru evenimente;
- inscrierea participantilor;
- grupuri si roluri;
- chat WebSocket/STOMP;
- notificari push;
- export PDF;
- endpoint-uri complete pentru profil;
- conversatii AI separate pe utilizator;
- paginare si filtre API.

Cand generezi cod, nu presupune ca aceste functii exista pana cand sunt implementate sau declarate explicit in backend.

## Endpoint-uri backend existente

```text
POST /register
POST /login
POST /log-out
POST /public/sendMailCode
POST /public/sendMail
POST /public/api/ollama/eventCreateRequest
POST /public/api/ollama/ask-ai
```

`/public/api/ollama/eventCreateRequest` asteapta:

```json
{
  "prompt": "Creaza un eveniment de alergare in parc maine la 18:00"
}
```

`/public/api/ollama/ask-ai` este momentan un placeholder.

## Reguli pentru cod

1. Foloseste TypeScript strict pentru React Native.
2. Foloseste Expo SDK si Expo Router.
3. Nu adauga chei API sau parole in codul frontend.
4. Foloseste Expo SecureStore pentru JWT si alte date sensibile.
5. Foloseste TanStack Query pentru server state.
6. Foloseste Zustand numai pentru state global local usor.
7. Izoleaza API-ul in module din `src/api/` si `src/features/`.
8. Nu apela Axios direct din componentele vizuale.
9. Foloseste Zod si React Hook Form pentru formulare.
10. Foloseste ecrane responsive pentru Android si iOS.
11. Trataza stari de loading, eroare, lista goala si lipsa retelei.
12. Nu bloca flow-ul principal cu functii backend lipsa.
13. Pentru functii lipsa, creeaza mai intai un mock API local.
14. Nu modifica secretul Gmail, parola MySQL sau alte valori sensibile din configurarea backendului.
15. Nu crea fisiere de plan, documentatie suplimentara sau notite aleacoste decat daca utilizatorul cere explicit.

## Tehnologie frontend recomandata

- Expo;
- React Native;
- TypeScript;
- Expo Router;
- TanStack Query;
- Zustand;
- Axios;
- React Hook Form;
- Zod;
- Expo SecureStore;
- React Native Maps;
- Expo Location;
- Expo Notifications;
- @stomp/stompjs pentru chatul viitor;
- Jest si React Native Testing Library.

## Pornirea backendului

Din PowerShell:

```powershell
cd "C:\Users\Gigabyte\Desktop\proiect nicu\ActiveConnectAI\backendActiveConnectAI"
.\mvnw.cmd spring-boot:run
```

Backendul asteptat este disponibil la `http://localhost:8080`.

Pe emulatorul Android foloseste, pentru backendul de pe acelasi calculator:

```text
http://10.0.2.2:8080
```

Pe un telefon fizic foloseste adresa LAN a calculatorului, de exemplu:

```text
http://192.168.1.10:8080
```

## Prompturi utile pentru Gemini CLI

Analiza proiectului:

```powershell
gemini "Analizeaza backendul si frontendul ActiveConnect. Identifica functiile implementate si lipsurile backendului."
```

Crearea aplicatiei Expo:

```powershell
gemini "Creaza proiectul React Native Expo cu TypeScript in frontendActiveConnectAI si configureaza Expo Router."
```

Crearea unui mock API:

```powershell
gemini "Adauga in frontend un mock API pentru evenimente, grupuri, inscrieri, participanti, profil si chat."
```

Integrarea API-ului AI:

```powershell
gemini "Integreaza POST /public/api/ollama/eventCreateRequest in frontend fara a presupune autentificare sau JWT."
```

Crearea hartii:

```powershell
gemini "Implementeaza ecranul Descopera cu React Native Maps si filtre pentru evenimente mock."
```
