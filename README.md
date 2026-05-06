# AI Assistant (Avito Tech Assignment) 🤖

Современное Android-приложение для взаимодействия с ИИ, поддерживающее текстовые чаты и генерацию изображений. Проект разработан в рамках технического задания для **Avito**.

## 📸 Screenshots
<p align="center">
  <img src="screenshots/auth.png" width="250" />
  <img src="screenshots/chats.png" width="250" />
  <img src="screenshots/chat_ai.png" width="250" />
</p>

## 🛠 Tech Stack & Libraries
- **UI:** Jetpack Compose (Declarative UI)
- **Architecture:** Clean Architecture + MVVM
- **DI:** Hilt
- **Async & Streams:** Kotlin Coroutines & Flow (StateFlow, SharedFlow)
- **Local DB:** Room + Paging 3 (для плавной подгрузки истории)
- **Backend/Auth:** Firebase Auth (Email & Google Sign-In)
- **Network:** Retrofit 2 & OkHttp
- **Images:** Coil

## 🚀 Key Features
- **Smart Paging:** Реализована пагинация сообщений через `Paging 3`, что обеспечивает высокую производительность при тысячах сообщений в чате.
- **Hybrid Auth:** Поддержка классической авторизации и Google Sign-In через Firebase.
- **Reactive UI:** Весь UI-слой построен на `StateFlow`, сбор данных происходит с учетом жизненного цикла (`collectAsStateWithLifecycle`).
- **Offline First:** Все чаты и сообщения кэшируются в Room, обеспечивая доступ к истории без интернета.
- **AI Capabilities:** Интеграция с API для генерации ответов и создания изображений по текстовому описанию.

## 🏗 Architecture Overview
Проект разделен на логические слои:
1. **Data Layer:** Репозитории, DAO (Room), API сервисы и мапперы.
2. **Domain Layer:** Use Cases (бизнес-логика), независимая от фреймворков.
3. **UI Layer:** Compose-экраны, работающие с ViewModel.

## 📦 Installation
1. Clone the repository: `git clone https://github.com`
2. Add your `google-services.json` to the `app/` folder.
3. Build and Run!
