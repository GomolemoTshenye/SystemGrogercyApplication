markdown_content = """# SmartGrocer - Product Info Manager

**Developer:** Gomolemo Tshenye (ST10341577)  
**Program:** IIE Bachelor of Computer and Information Science in Application Development  
**Institution:** Emeris (Pretoria Campus)

## 📌 Overview
SmartGrocer is a lightweight, mobile-based Android application designed for local grocery store chains. It serves as a product management tool, enabling store managers to seamlessly add new inventory items and monitor all available products in real-time from a centralized cloud database.

## 🚀 Features
* **Real-time Synchronization:** Utilizes Firebase Realtime Database to instantly update product listings across all connected devices.
* **Product Entry System:** A dedicated interface (`AddProductActivity`) to input product details including:
  * Product Name
  * Price (ZAR)
  * Category (e.g., Dairy, Produce)
  * Stock Availability (In Stock / Out of Stock switch)
* **Dynamic Inventory Dashboard:** Displays all stored products in a highly optimized, scrollable list (`ProductListActivity`) using Android's `RecyclerView`.
* **Data Validation:** Built-in checks to ensure all required fields are populated and price entries are valid numbers before database submission.

## 🛠️ Technology Stack
* **Language:** Kotlin
* **Environment:** Android Studio
* **Minimum SDK:** API 24 (Android 7.0)
* **Target SDK:** API 36
* **Database:** Firebase Realtime Database
* **UI Components:** `RecyclerView`, `CardView`, `ConstraintLayout`, `FloatingActionButton`, Material Components.

## 📁 Project Structure
The application follows a clean architectural approach, separating data models, UI binding, and core logic:
