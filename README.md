# Tic-Tac-Toe Game with Java Swing, Login, Statistics, and Database

## Student Information
* **Name:** Fitrah Mubarak Samsir
* **Student ID:** 5026251111
* **Class:** A
* **Course:** ES234211 – Programming Fundamental

---

## Project Description
This project is a complete, simple desktop game application for **Tic-Tac-Toe** built using **Java Swing** for the graphical user interface (GUI) and **PostgreSQL** for database storage. 

The application implements a multi-frame user flow that allows players to sign in using their database credentials, play interactive game matches of Tic-Tac-Toe against the computer, keep track of personal statistics (wins, losses, draws, and score), and view the global Top 5 Leaderboard table.

---

## Features
1. **Secure Database Login:** Authenticates player credentials against a PostgreSQL database. Displays validation alerts on empty fields or incorrect credentials.
2. **Interactive Swing Game Board:** A polished 3x3 grid that updates dynamically. Detects win, lose, and draw states after each move.
3. **Computer AI opponent:** Generates automatic moves on the board after the player has completed their turn.
4. **Statistics Management:** Automatically calculates and updates the database records on game completion:
   - **Win:** +10 points
   - **Draw:** +3 points
   - **Lose/Forfeit:** +0 points
5. **My Statistics:** A personal statistics window showing the logged-in player's up-to-date username, wins, losses, draws, and total score.
6. **Top 5 Leaderboard:** Retrieves and displays the top 5 players sorted by score (descending), then wins (descending) using a Swing `JTable`.
7. **Clean Navigation flow:** Smoothly transitions between the login page, main menu, game, personal statistics, and leaderboard frames.

---

## Database Schema
The database uses a single table `players` to store user authentication details and statistics.

### Table Structure: `players`
| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | `SERIAL` | `PRIMARY KEY` | Unique player identifier |
| `username` | `VARCHAR(50)` | `NOT NULL`, `UNIQUE` | Unique login username |
| `password` | `VARCHAR(100)` | `NOT NULL` | Login password |
| `wins` | `INT` | `DEFAULT 0` | Total matches won |
| `losses` | `INT` | `DEFAULT 0` | Total matches lost |
| `draws` | `INT` | `DEFAULT 0` | Total matches drawn |
| `score` | `INT` | `DEFAULT 0` | Total accumulated score points |

The SQL setup code is located in: [database/schema.sql](database/schema.sql)

---

## Class Explanation
The program is divided into modular classes based on Object-Oriented Programming (OOP) guidelines:

1. **`Main`**: The main entry point. Sets the system's look-and-feel and launches the `LoginFrame`.
2. **`DatabaseManager`**: Manages the JDBC connection settings for the PostgreSQL database.
3. **`Player`**: A model class representing player data fields with standard getters.
4. **`PlayerService`**: Handles database service methods (validating login, saving/updating statistics, fetching leaderboard records, reloading player data).
5. **`GameLogic`**: Coordinates the internal state of the 3x3 game board, validating moves, determining victory or draw conditions, and choosing computer move targets.
6. **`LoginFrame`**: The graphical Swing sign-in interface.
7. **`MainMenuFrame`**: The main menu window with buttons to play, view statistics, open leaderboards, or exit.
8. **`GameFrame`**: The graphical Swing board panel for active play against the computer AI.
9. **`StatisticsFrame`**: Swing window showing the logged-in player's detailed statistics card.
10. **`TopScorersFrame`**: Displays the leaderboard containing the Top 5 players in a non-editable Swing `JTable`.

---

## How to Set Up and Run

### Prerequisites
1. **Java Development Kit (JDK)**: Make sure you have JDK 8 or higher installed and configured in your system environment variables.
2. **PostgreSQL Server**: Ensure PostgreSQL server is running locally (e.g., via pgAdmin, direct installation, or docker).
3. **JDBC Driver**: The PostgreSQL JDBC driver is required. The compiler scripts will download it automatically.

### Step 1: Initialize the Database
1. Open your DBeaver database manager or pgAdmin.
2. Connect to your local PostgreSQL server, create a database named `game_project`, and run the SQL statements inside `database/schema.sql` on that database.

### Step 2: Configure Connection Credentials
If your PostgreSQL username or password is not the default (`postgres` with empty password `""`), update them in `src/DatabaseManager.java`:
```java
private static final String URL = "jdbc:postgresql://localhost:5433/game_project";
private static final String USER = "postgres";   // Change if needed
private static final String PASSWORD = "Fitrah4SBD";       // Change if needed
```

### Step 3: Compile and Run

#### Option A: Using the Batch script (Recommended for Windows)
Double-click `run.bat` or run it in Command Prompt:
```cmd
run.bat
```
*This script will automatically check for the PostgreSQL driver, download it if missing, compile all source files, and launch the login screen.*

#### Option B: Using PowerShell
Run the PowerShell script:
```powershell
./run.ps1
```

#### Option C: Manual Compilation (Command Line)
If compiling manually, navigate to the project directory and run:
```cmd
:: Create directories
mkdir bin

:: Compile Java files with JDBC driver in classpath
javac -d bin -cp "bin;lib/*" src\*.java

:: Run the Main class
java -cp "bin;lib/*" Main
```

---

## Screenshots of the GUI

### 1. Login Window
![Login Window](screenshots/login-window.png)

### 2. Main Menu Window
*(Provides access to all game options and greets the logged-in player)*

### 3. Game Board
![Game Window](screenshots/game-window.png)

### 4. Leaderboard (Top 5 Scorers)
![Top Scorers Leaderboard](screenshots/top-scorers-window.png)

---

## Submission Media Links
* **GitHub Repository:** https://github.com/fitrahmubarak2121-star/student-swing-game-project/
* **YouTube Demo Video:** https://www.youtube.com/watch?v=5q7Utwec9_c
