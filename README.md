# Guess The Word

A 5-letter word guessing game developed using **Java, Spring Boot, MongoDB, HTML, CSS, and JavaScript**.

The application supports two types of users: **Admin** and **Player**. Players can register, log in, and play the word guessing game, while the Admin can view game reports.

---

## 🔑 Default Admin Credentials

> ⚠️ These credentials are for **development/demo purposes only**.

| Field    | Value      |
|----------|------------|
| Username | `admin`    |
| Password | `Admin$123`|

---

## Technologies Used

- Java 17
- Spring Boot 4
- Spring Security
- Spring Data MongoDB
- MongoDB
- Maven
- HTML, CSS, JavaScript

---

## Features

### Player
- Register / Login
- Random 5-letter word selection
- Max 3 games/day, 5 guesses/game
- Color-coded letter feedback (🟩 correct spot, 🟧 wrong spot, ⬜ not in word)
- Game & guess history stored in MongoDB

### Admin
- Predefined admin account
- Admin dashboard with daily & user-specific reports

---

## Running Locally

**Prerequisites:** Java 17, Maven, MongoDB running on `localhost:27017`

```bash
# Clone
git clone https://github.com/AnirudhAvula/guess_the_word_java.git
cd guess_the_word_java

# Run
mvn spring-boot:run
```

Then open: `http://localhost:8080`

---

## API Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/register` | Register a new player |
| POST | `/auth/login` | Authenticate a user |
| POST | `/game/start` | Start a new game |
| POST | `/game/guess` | Submit a guess |
| GET | `/admin/report/daily?date=YYYY-MM-DD` | Daily stats |
| GET | `/admin/report/user/{username}` | User-specific stats |

---

## Validation Rules

- **Username:** min 5 characters
- **Password:** min 5 chars, must include a letter, a number, and one of `$ % *`
- **Word/Guess:** exactly 5 uppercase letters

---

## Repository

[https://github.com/AnirudhAvula/guess_the_word_java](https://github.com/AnirudhAvula/guess_the_word_java)
