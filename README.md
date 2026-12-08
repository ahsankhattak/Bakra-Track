
# 🐐 BakraTrack — Goat Farm Management System

> A clean, easy-to-use desktop app for goat farmers to track their herd, care for animals, and sell with printed receipts — all in one place.

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-green)
![OOP](https://img.shields.io/badge/Concepts-OOP-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)

---

## 📖 About

**BakraTrack** is a Java Swing desktop application that helps a goat farmer manage day-to-day farm work. Add goats, feed and vaccinate them, sell them to buyers, and generate receipts automatically. Data is saved to simple text files, so your records are still there the next time you open the app.

It was built as an Object-Oriented Programming project and demonstrates core OOP principles in a real-world setting.

---

## ✨ Features

### 📊 Dashboard
- Live farm overview with four summary cards:
  - **Total Goats**
  - **Available for Sale**
  - **Goats Sold**
  - **Total Revenue** (in Rs.)

### 🐐 Manage Goats
- Add a goat with **Tag, Breed, Age (months) and Weight (kg)**
- **Feed** goats to increase their weight
- **Vaccinate** goats
- **Sell** goats to a buyer
- **Remove** goats from the herd
- Filter the table by **All / Available / Sold**
- Table shows each goat's vaccination status, status and **auto-calculated price**

### 🧾 Sales & Receipts
- Full sales history with receipt number, goat tag, breed, buyer and price
- **Receipt preview** for every sale

### 💾 Data Saving
- Save everything with one click (**Save to File**)
- Data is stored in `goats.txt` and `sales.txt` and loads automatically on startup

---

## 📏 Business Rules

BakraTrack protects your data with built-in validation:

| Rule | Detail |
|------|--------|
| Unique tags | Two goats cannot share the same tag |
| Age | Must be between 1 and 200 months |
| Weight | Must be between 1 and 150 kg |
| Feeding | Up to 10 kg per feeding; sold goats cannot be fed |
| Selling | Goat must be **at least 12 months old** and **vaccinated** |
| Pricing | **Rs. 1,500 per kg** of body weight |
| Receipts | Numbered automatically, starting from 1001 |

---

## 🧠 OOP Concepts Used

| Concept | Where it appears |
|---------|------------------|
| **Abstraction** | `Animal` abstract class with abstract `calculatePrice()` |
| **Inheritance** | `Goat` extends `Animal` |
| **Interfaces** | `Careable` (feed, vaccinate) and `Sellable` (pricing) |
| **Encapsulation** | Private fields with getters and setters |
| **Polymorphism / Overloading** | Overloaded `feed()` method in `Goat` |
| **Enums** | `GoatStatus` (`AVAILABLE`, `SOLD`) |
| **Custom Exceptions** | `InvalidDataException` for validation errors |
| **Static members** | Goat counter and receipt number generator |
| **File I/O** | Reading and writing records with `BufferedReader` / `BufferedWriter` |
| **Collections** | `ArrayList` for goats and sales |

---

## 🗂️ Project Structure

```
BakraTrack/
└── src/
    ├── BakraTrackApp.java        # Main window, sidebar, menu, app entry point
    ├── DashboardScreen.java      # Screen 1: farm summary
    ├── GoatsScreen.java          # Screen 2: manage goats
    ├── SalesScreen.java          # Screen 3: sales and receipts
    ├── Farmer.java               # Core logic: add, feed, sell, save, load
    ├── Animal.java               # Abstract base class
    ├── Goat.java                 # Goat model
    ├── Sale.java                 # Sale and receipt model
    ├── Careable.java             # Interface: care actions
    ├── Sellable.java             # Interface: pricing
    ├── GoatStatus.java           # Enum: AVAILABLE / SOLD
    └── InvalidDataException.java # Custom exception
```

---

## 🚀 Getting Started

### Requirements
- **Java JDK 11 or higher** (tested with JDK 21)

Check your version:
```bash
java -version
```

### Run the app

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/BakraTrack.git
   cd BakraTrack/src
   ```

2. **Compile**
   ```bash
   javac *.java
   ```

3. **Run**
   ```bash
   java BakraTrackApp
   ```

The app window will open on the Dashboard screen.

---

## 🖱️ How to Use

1. Open **Manage Goats** and fill in Tag, Breed, Age and Weight, then click **Add Goat**.
2. Select a goat in the table and click **Feed** or **Vaccinate**.
3. Once a goat is 12+ months old and vaccinated, click **Sell Goat** and enter the buyer's name.
4. A receipt appears right away. Find it later under **Sales & Receipts**.
5. Click **Save to File** to keep your data.

---

## 🛠️ Built With

- **Java** — core language
- **Java Swing / AWT** — graphical user interface
- **Text files** — simple data storage

---

## 🔮 Future Improvements

- Database support (MySQL / SQLite)
- Edit existing goat details
- Search by tag or breed
- Print or export receipts as PDF
- Support for other livestock (sheep, cows)
- Charts for revenue and herd growth

---

## 👤 Author

**Ahsan**
Built as an Object-Oriented Programming project.

⭐ If you found this project useful, consider giving it a star!
