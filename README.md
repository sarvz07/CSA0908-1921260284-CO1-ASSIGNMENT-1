# CSA09 – Programming in Java | Assignment 1 – CO1

**Project:** Community Health-Centre Appointment and Queue Management System  
**Student name:** D.Ssarvesh  
**Register number:** 1921260284  
**GitHub repository:** `CSA09-<RegisterNumber>-Assignment1`  
**Java version:** Java 17 or later  
**Build:** Plain `javac` (no external libraries)




### Windows PowerShell

```powershell
New-Item -ItemType Directory -Force out
javac -d out src\model\*.java src\service\*.java src\app\Main.java
java -cp out app.Main
```

### macOS / Linux

```bash
mkdir -p out
javac -d out src/model/*.java src/service/*.java src/app/Main.java
java -cp out app.Main
```



## Suggested Git workflow

```bash
git init
git add README.md questions/
git commit -m "Add assignment analysis and design answers"
git add src/model/
git commit -m "Add Java model classes"
git add src/service/
git commit -m "Add appointment queue and billing services"
git add src/app/ tests/
git commit -m "Add integrated prototype and test plan"
git add evidence/
git commit -m "Add execution evidence"
git branch -M main
git remote add origin https://github.com/
git push -u origin main
```

`evidence/` 
