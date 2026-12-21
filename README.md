# Galaxy Trucker

Adattamento digitale in Java e JavaFX del gioco da tavolo Galaxy Trucker, con costruzione della nave tramite interfaccia grafica e fase di volo interattiva da console.

## Funzionalità principali

- Configurazione partita da console per 2–4 giocatori su tre livelli (I, II e III).
- Costruzione della nave a turni con interfaccia grafica, rotazione dei componenti e plancia di volo.
- Controllo automatico dei collegamenti tra tessere e dei vincoli di piazzamento per motori e cannoni.
- Rimozione automatica dei componenti disconnessi a fine costruzione e in seguito agli impatti.
- Fase di volo a carte da console con gestione di giorni di volo, equipaggio, energia, merci e difese (scudi e cannoni).
- Calcolo finale di crediti, merci e premio ordine di arrivo.

## Avvio rapido

Al momento non è pubblicata una release precompilata: avvia il progetto da sorgente seguendo le istruzioni sotto.

**Requisiti:** JDK 22 o superiore. Le dipendenze JavaFX `24.0.1` (con librerie native per Windows), Jackson `2.19.0`, le immagini dei componenti e i file dati sono già inclusi nella repository e non vanno scaricati a parte.

## Avvio da sorgente

### Eclipse

1. Importa la cartella `Galaxy Trucker` come progetto Java esistente.
2. Verifica che il progetto usi un JDK 22 o superiore.
3. Apri **Run Configurations** per `galaxyTrucker.Main` e aggiungi in **VM arguments**:

```text
--module-path "${project_loc}/libs/JavaFX/lib" --add-modules javafx.controls,javafx.graphics,javafx.fxml
```

4. Avvia il programma e scegli dalla console numero di giocatori e livello per aprire la finestra di costruzione.

### Da terminale (dopo la compilazione)

Dalla cartella `Galaxy Trucker` (Windows PowerShell):

```powershell
java --module-path libs/JavaFX/lib --add-modules javafx.controls,javafx.graphics,javafx.fxml -cp "bin;resources;src;libs/Jackson/*" galaxyTrucker.Main
```

## Compilazione locale

Dalla root della repository (Windows PowerShell):

```powershell
cd "Galaxy Trucker"
New-Item -ItemType Directory -Force -Path bin | Out-Null
$sources = (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
javac --module-path libs/JavaFX/lib --add-modules javafx.controls,javafx.graphics,javafx.fxml -cp "libs/Jackson/*" -d bin $sources
```

Al termine puoi avviare l'app con il comando riportato in **Avvio da sorgente**.

## Struttura essenziale della repository

```text
GalaxyTrucker/
├── Galaxy Trucker/
│   ├── libs/        # JavaFX 24.0.1 (Windows) e Jackson 2.19.0 già inclusi
│   ├── resources/   # Immagini dei componenti navali
│   ├── src/         # Sorgenti Java, dati carte (CSV) e componenti (JSON)
│   └── bin/         # Output della compilazione locale
├── Regole.pdf       # Regolamento di riferimento
├── CHANGELOG.md     # Riepilogo delle versioni
├── LICENSE          # Licenza MIT
└── README.md
```

## Licenza e crediti

- **Autore:** [AleBenUni](https://github.com/AleBenUni) — repository [GalaxyTrucker](https://github.com/AleBenUni/GalaxyTrucker).
- **Licenza:** rilasciato sotto [MIT License](LICENSE) (`Copyright (c) 2025 AleBenUni`).
