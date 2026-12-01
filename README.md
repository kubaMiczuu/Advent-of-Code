# 🎄 Advent of Code Solutions
This repository contains my solutions to [Advent of Code](https://adventofcode.com), an annual programming challenge held every December.
Each year features many puzzles that test algorithmic thinking, problem-solving, and creativity.

## 🛠️ Tech stack
- Java 21
- Maven

## 🔑 Puzzle inputs
Puzzle inputs are **not included** in this repository. [Advent of Code asks](https://adventofcode.com/about) not to share them publicly.

To run a solution, log in to [adventofcode.com](https://adventofcode.com), copy your input for a given day and save it as `puzzle.txt` in the matching resources folder:
```text
src/main/resources/adventofcode<YEAR>/day<XX>/puzzle.txt
```

---

## 📅 2025
Kept as an archive of how I solved the puzzles back then. Only the project layout was migrated to Maven; the solution logic is untouched.

### Structure
```text
src/main/
├── java/adventofcode2025/
│   ├── day01/Day1.java
│   ├── day06/
│   │   ├── part1/Day6part1.java
│   │   └── part2/Day6part2.java
│   └── ...
└── resources/adventofcode2025/
    ├── day01/puzzle.txt   <- your input goes here
    └── ...
```
Each day lives in its own package. Days with separate solutions for both parts have `part1` / `part2` subpackages.

### How to run
Run the `main` method of the day's class from your IDE, **with the project root as the working directory** (IntelliJ's default), or from the terminal in the project root:
```bash
mvn compile
java -cp target/classes adventofcode2025.day01.Day1
```

---

## 🧠 My goals for the event
- Practice clean and efficient coding
- Explore algorithms and data structures
- Build a personal archive of puzzle solutions and track my progress year by year
- Enjoy the festive challenge!

Feel free to explore, fork, or contribute.
