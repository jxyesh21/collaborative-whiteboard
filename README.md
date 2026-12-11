🎨 Collaborative Whiteboard Application

A real-time collaborative whiteboard application that allows multiple users to draw simultaneously on a shared canvas. Built using React, Spring Boot and WebSockets to enable instant communication between connected users.

## 🚀 Overview

The Collaborative Whiteboard is a full-stack web application designed to make remote collaboration easier. Multiple users can access the same whiteboard and see drawing updates in real time without refreshing the page.

The application uses WebSocket communication with STOMP and SockJS to exchange drawing events between the frontend and backend.

## ✨ Features

- **Real-Time Collaborative Drawing:** Multiple users can draw simultaneously on a shared canvas.
- **Colour Selection:** Choose different colours for drawing.
- **Canvas Erasing:** Clear the whiteboard with a single click.
- **PNG Export:** Export the whiteboard content as a PNG image.
- **Automatic Updates:** Drawing events are broadcast to connected users in real time.
- **Responsive Interface:** Interactive frontend built using React.

## 🛠️ Tech Stack

| Layer | Technologies |
|---|---|
| Frontend | React, JavaScript, Vite |
| Backend | Java, Spring Boot |
| Real-Time Communication | WebSocket, STOMP, SockJS |
| Drawing | HTML5 Canvas API |
| Styling | CSS |
| Build Tools | npm, Maven |
| Version Control | Git, GitHub |

## 🏗️ Architecture

The application follows a client-server architecture.

### Communication Flow

1. A user draws on the React canvas.
2. The frontend captures drawing coordinates, colour and stroke width.
3. The STOMP client sends the drawing event to the Spring Boot backend.
4. The backend receives the event through a WebSocket message handler.
5. Spring Boot broadcasts the drawing event to subscribers.
6. All connected clients receive the event and update their canvases.

### Architecture Diagram

```text
       User 1                         User 2
          |                              |
          v                              v
   React Frontend                 React Frontend
          |                              ^
          |                              |
          v                              |
       STOMP Client                 STOMP Client
          |                              ^
          |                              |
          +---------- WebSocket ---------+
                         |
                         v
                 Spring Boot Backend
                         |
                  STOMP Message Broker
                         |
                         v
                  /topic/drawings
                         |
                  Broadcast Events
                         |
                  All Subscribers
```

## 📁 Project Structure

```text
collaborative-whiteboard/
│
├── collabrative-without-backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/
│   │   │   │       └── collabrative_without_backend/
│   │   │   │           ├── config/
│   │   │   │           │   └── WebSocketConfig.java
│   │   │   │           ├── controller/
│   │   │   │           │   └── WhiteBoardController.java
│   │   │   │           ├── model/
│   │   │   │           │   ├── Stroke.java
│   │   │   │           │   ├── Comment.java
│   │   │   │           │   └── Reaction.java
│   │   │   │           └── CollabrativeWithoutBackendApplication.java
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── mvnw.cmd
│
├── whiteboard-frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   ├── index.css
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK
- Node.js and npm
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/jxyesh21/collaborative-whiteboard.git
```

Navigate to the project directory:

```bash
cd collaborative-whiteboard
```

### 2. Start the Spring Boot Backend

Open a terminal and navigate to:

```bash
cd collabrative-without-backend
```

Run the application on Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8080
```

### 3. Start the React Frontend

Open another terminal and navigate to:

```bash
cd collaborative-whiteboard/whiteboard-frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend runs at:

```text
http://localhost:5173
```

### 4. Access the Application

Open the frontend URL in your browser:

http://localhost:5173

Open the same application in another browser window or device to test real-time collaborative drawing.

## 🔌 WebSocket Communication

The application uses STOMP over WebSocket with SockJS for real-time communication.

| Destination | Purpose |
|---|---|
| `/ws` | WebSocket connection endpoint |
| `/app/draw` | Send drawing events to the backend |
| `/topic/drawings` | Receive broadcast drawing events |
| `/app/erase` | Send canvas erase events |
| `/topic/erase` | Receive canvas erase notifications |

## 🎯 Learning Outcomes

Through this project, I explored:

- Building full-stack applications using React and Spring Boot.
- Implementing real-time communication using WebSockets.
- Understanding STOMP messaging and SockJS.
- Managing frontend state using React Hooks.
- Working with the HTML5 Canvas API.
- Understanding client-server communication and message broadcasting.

## 👨‍💻 Author

**Jayesh**

GitHub: [@jxyesh21](https://github.com/jxyesh21)

---

⭐ If you find this project interesting, consider giving the repository a star!
