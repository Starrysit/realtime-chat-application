# ⚡ Real-Time Full-Stack Chat Engine

A high-performance, real-time single-room chat application built with a decoupled architecture utilizing a **Spring Boot** backend engine, **MongoDB** database persistence, and a reactive **React.js** browser interface.

---

## 🛠️ Tech Stack & Architecture

- **Frontend:** React.js, `@stomp/stompjs`, `sockjs-client`, HTML5/CSS3 (Sleek Dark Theme)
- **Backend:** Java, Spring Boot, Spring WebSocket (STOMP Protocol), Spring Security, Lombok
- **Database:** MongoDB (NoSQL document store for persistent message histories)

---

## 🚀 Key Features

- **Bi-Directional WebSocket Tunneling:** Low-latency, full-duplex message transmission using STOMP over SockJS.
- **Targeted Private Queues:** Messages are dynamically routed to specific user session queues instead of broad public broadcasting.
- **Asynchronous Data Persistence:** Every live chat transmission is structured as a document and instantly indexed inside MongoDB for permanent archival.
- **Automatic History Fetching:** Restoring chat screens dynamically queries standard HTTP REST endpoints to load past conversations seamlessly.

---

## ⚙️ How to Setup and Run Locally

### Prerequisites
- Node.js (v16+ recommended)
- Java JDK 17+
- Local MongoDB Instance running on port `27017`

### 1. Launch the Backend Server
1. Clone the repository.
2. Open the root folder in your preferred IDE (e.g., IntelliJ IDEA).
3. Let Maven import dependencies via `pom.xml`.
4. Run `ChatAppApplication.java`. The server will boot up on `http://localhost:8080`.

### 2. Launch the Frontend UI
1. Open your terminal and navigate to the frontend directory:
   ```bash
   cd chat-ui