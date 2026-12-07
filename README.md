# Kanban Board

## Projektidé

Kanban Board är en textbaserad Kanban-tavla utvecklad i Java.

Programmet fungerar som en förenklad version av GitHub Projects och körs direkt i terminalen.

Användaren kan:

- Skapa uppgifter
- Visa uppgifter
- Flytta uppgifter mellan kolumner
- Ta bort uppgifter
- Spara uppgifter mellan körningar

---

## Kolumner

Programmet använder tre statusar:

- TODO
- IN_PROGRESS
- DONE

---

## Exempel

```text
+--------------------------+ +--------------------------+ +--------------------------+
| TODO                     | | IN_PROGRESS              | | DONE                     |
+--------------------------+ +--------------------------+ +--------------------------+
| [436] Skriva README      | | [214] Skriva tester      | | [817] Skapa GitHub       |
| [326] Fixa buggar        | |                          | |                          |
+--------------------------+ +--------------------------+ +--------------------------+

1. Skapa uppgift
2. Flytta uppgift
3. Ta bort uppgift
4. Avsluta
```

---

## Projektstruktur

```text
UVV-grupp1-KANBAN
│
├── README.md
├── pom.xml
├── .gitignore
├── tasks.txt
│
└── src
    ├── main
    │   └── java
    │       └── se.uvvgrupp1.kanban
    │           ├── Main.java
    │           ├── KanbanCLI.java
    │           ├── KanbanBoard.java
    │           ├── Task.java
    │           ├── TaskManager.java
    │           ├── TaskFileManager.java
    │           └── Status.java
    │
    └── test
        └── java
            └── se.uvvgrupp1.kanban
                ├── TaskTest.java
                ├── TaskManagerTest.java
                ├── TaskFileManagerTest.java
                ├── KanbanBoardTest.java
                └── KanbanCLITest.java
```

---

## Maven-kommandon

### Kompilera projektet

```bash
mvn compile
```

### Köra tester

```bash
mvn test
```

### Bygga projektet

```bash
mvn clean package
```

### Starta programmet

```bash
mvn exec:java
```

---

## Klassbeskrivningar

### Main

Programmets startpunkt.

Ansvarar för att starta programmet genom att skapa och starta `KanbanCLI`.

---

### KanbanCLI

Programmets användargränssnitt.

Ansvarar för:

- Menyer
- Inmatning från tangentbordet
- Utskrift av Kanban-tavlan
- Felhantering
- Kommunikation mellan användaren och programmets logik

---

### Task

Representerar en uppgift på tavlan.

Varje uppgift innehåller:

- ID
- Titel
- Status

Exempel:

```text
ID: 1
Titel: Skriva README
Status: TODO
```

---

### Status

Representerar de olika kolumnerna på tavlan.

Möjliga värden:

```text
TODO
IN_PROGRESS
DONE
```

---

### KanbanBoard

Ansvarar för att visa Kanban-tavlan.

KanbanBoard grupperar uppgifter efter status och formaterar dem för utskrift i terminalen.

---

### TaskManager

Ansvarar för programmets logik.

Används för att:

- Skapa uppgifter
- Flytta uppgifter
- Ta bort uppgifter
- Generera unika ID:n

---

### TaskFileManager

Ansvarar för filhantering.

Används för att:

- Läsa uppgifter från fil
- Skriva uppgifter till fil

---

## Tester

Projektet innehåller enhetstester för:

- Task
- TaskManager
- TaskFileManager
- KanbanBoard

Tester skrivna med JUnit körs med:

```bash
mvn test
```

---

## tasks.txt

Alla uppgifter sparas i:

```text
tasks.txt
```

Format:

```text
id;title;status
```

Exempel:

```text
1;Skriva README;TODO
2;Skriva tester;IN_PROGRESS
3;Skapa GitHub-repo;DONE
```

Filen läses in när programmet startar och skrivs om när uppgifter skapas, flyttas eller tas bort.

---
