# 🎙️ Audio Transcription App (Spring Boot + React + AI)

## 📌 Overview

The **Audio Transcription App** is a full-stack application that converts audio files into text using AI. It integrates a **React frontend** for file upload and a **Spring Boot backend** powered by **Spring AI + OpenAI Whisper** for accurate speech-to-text conversion.

---

## 🚀 Features

* 🎧 Upload audio files via React UI
* 🤖 AI-powered transcription using Whisper model
* 🌐 Supports multiple formats (`.mp3`, `.wav`, `.m4a`)
* ⚡ Real-time transcription results
* 🔗 REST API integration between frontend & backend
* ❌ Error handling & validation
* 🔐 Secure API key configuration

---

## 🛠️ Tech Stack

### 🔹 Backend

* Spring Boot
* Spring AI
* OpenAI Whisper
* Java 17+
* Maven

### 🔹 Frontend

* React.js
* Axios
* HTML, CSS

---

## 📂 Project Structure

```id="p0kqsl"
audio-transcribe/
│── backend/
│   ├── src/main/java/com/audio/transcribe/
│   ├── src/main/resources/
│   └── pom.xml
│
│── frontend/
│   ├── src/
│   │   └── AudioUploader.js
│   └── package.json
│
│── README.md
```

---

## ⚙️ Configuration

### 🔑 Backend API Key

Set OpenAI API key:

```bash id="l4s67n"
export API_KEY=your_openai_api_key
```

### 📄 application.properties

```properties id="cw0p5q"
spring.application.name=audio-transcribe
spring.ai.openai.api-key=${API_KEY}
spring.ai.openai.audio.transcription.options.model=whisper-1
spring.ai.openai.audio.transcription.options.response-format=text
```

---

## ▶️ Running the Application

### 🔹 Backend (Spring Boot)

```bash id="f8k9tb"
cd backend
mvn clean install
mvn spring-boot:run
```

Runs at:

```
http://localhost:8080
```

---

### 🔹 Frontend (React)

```bash id="pl2tcb"
cd frontend
npm install
npm start
```

Runs at:

```
http://localhost:3000
```

---

## 🔗 API Endpoint

### POST `/api/transcribe`

#### 📥 Request

* Multipart form-data
* Key: `file` (audio file)

#### 📤 Response

```text id="8l0ptu"
Hello, this is your transcribed text.
```

---

## 🧪 Testing Flow

1. Open React UI (`localhost:3000`)
2. Upload audio file
3. Click **Upload and Transcribe**
4. View transcription instantly

---

## ⚠️ Error Handling

* ❌ No file selected → 400 error
* ❌ API failure → 500 error
* ❌ Invalid file → handled gracefully

---

## 🔄 Future Enhancements

* 🌍 Multi-language auto-detection
* 📝 Save transcription history
* ☁️ AWS S3 integration
* 🎧 Audio preview before upload
* 🔐 JWT authentication
* 📊 Dashboard for analytics

---

## 🤝 Contribution

1. Fork the repo
2. Create a branch
3. Commit changes
4. Open PR

---

## 👩‍💻 Author

**Niranjana Charty**
Java Full Stack Developer

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub!

---
