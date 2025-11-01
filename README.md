# 🛍️ Revest Product Browser App (Kotlin Multiplatform Assignment)

A Kotlin Multiplatform (KMM) Product Browser application built using **Compose Multiplatform**, **Clean Architecture**, **Ktor**, and **StateFlow**.  
This app displays a list of products fetched from a public API. Product details screen integration is in progress.

---

## 🚀 Project Overview

This app was developed as part of the **Revest Solutions – Senior Kotlin Multiplatform Engineer** technical assignment.

The goal is to build a **Product Browser App** that:
- Fetches product data using **Ktor Client**.
- Displays it in a responsive UI using **Compose Multiplatform**.
- Uses **Clean Architecture** with **MVI pattern** for scalability and separation of concerns.
- Manages state using **StateFlow** for reactive updates.

---

## 📱 Features Implemented

✅ **Product List Screen**
- Displays a scrollable list of products with title, description, and price.
- Built using **Jetpack Compose Multiplatform**.

✅ **Network Integration**
- API integration via **Ktor Client** in the shared module.
- Common HTTP client used across platforms.

✅ **Clean Architecture Layers**
- **Domain Layer:** Business logic and models.
- **Data Layer:** Ktor-based API service and repository implementation.
- **Presentation Layer:** MVI architecture with ViewModel and State management using StateFlow.

✅ **Multiplatform Support**
- Works across Android and Desktop (Compose Multiplatform).

---

## ⚙️ Tech Stack

| Layer | Technology |
|-------|-------------|
| UI | Jetpack Compose Multiplatform |
| State Management | StateFlow (Kotlin Coroutines) |
| Networking | Ktor Client |
| Architecture | Clean Architecture + MVI |
| Language | Kotlin Multiplatform (KMP) |
| Dependency Injection | Manual (no DI framework used) |

---

## 🧠 Architecture Overview

Presentation (Compose UI + ViewModel)
↓
Domain (UseCases, Models)
↓
Data (Ktor API + Repository)


### Key Components:
- **`ProductListViewModel`** → Handles UI state and events.
- **`ProductListState`** → Represents current UI data (loading, success, error).
- **`ProductListEvent`** → Defines UI actions (LoadProducts, Retry, etc).
- **`ProductRepository`** → Abstract data source.
- **`KtorProductRepository`** → Concrete implementation fetching from API.

---
