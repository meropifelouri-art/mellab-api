# Meal Lab Project 🍳

A Recipe Management Application using TheMealDB API and JavaFX.

## 📂 System Architecture

The project is designed as a modular system consisting of two distinct Maven components:

* **`meallab-api`**: A Java library responsible for connecting to **TheMealDB API**, modeling the data, and handling JSON parsing.
* **`MealsFX`**: A Desktop Application (GUI) built with **JavaFX** that provides the user interface and manages local data persistence.

---

## 🚀 Features

* **Smart Search:** Find recipes by name instantly via the API.
* **Detailed View:** View ingredients, measurements, and cooking instructions in a clean layout.
* **Favorites & History:**
  * **Save** your favorite recipes to a local list.
  * **Track** your cooked meals in a separate history tab.
  * **Persistence:** All data is stored locally in JSON files (`favorites.json`, `cooked.json`) for offline access.
* **Robust Design:** Modern UI styled with CSS and structured using the Scene Factory pattern.

---

## 🛠 Technologies Used

* **Java 17+** (LTS)
* **Maven** (Project & Dependency Management)
* **JavaFX** (Graphical User Interface)
* **Jackson** (JSON Parsing & Serialization)
* **Unirest / Java HttpClient** (API Connection)
* **JUnit 5** (Unit Testing)

---

## 💻 Execution Instructions

To run the application locally, follow these steps:

1. **Prerequisites:** Ensure you have **JDK 17** or later and **Maven** installed.
2. **Clone:** Download this repository to your local machine.
3. **Build the Library (Important):**
   * Navigate to the `meallab-api` folder.
   * Run: `mvn clean install`
   * *This installs the backend library so the app can use it.*
4. **Run the App:**
   * Navigate to the `MealsFX` folder.
   * Run: `mvn javafx:run`
   * *Alternatively, import as "Existing Maven Project" in Eclipse and run `App.java`.*

---

## 🧪 Testing

The project includes automated Unit Tests to ensure reliability.
* **API Tests:** Located in `meallab-api/src/test/java`. Verifies API connectivity and JSON parsing.
* **App Tests:** Located in `MealsFX/src/test/java`. Verifies the Persistence Layer (Data Manager).

---

## 👥 Contributors

* **Konstantinos Filopoulos** - *Backend, API Logic & Testing*
* **Meropi Felouri** - *Frontend (JavaFX), UI Design & Persistence*

**University of Piraeus** | Department of Digital Systems | 2025-2026
