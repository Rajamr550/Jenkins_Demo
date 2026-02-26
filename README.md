# Jenkins CI/CD Demo — Spring Boot App 🚀

A **Spring Boot 3 + Java 21** application with full **CI/CD**, **Docker**, and **GitHub Actions** support.

[![CI/CD Pipeline](https://github.com/Rajamr550/Jenkins_Demo/actions/workflows/ci-cd.yml/badge.svg)](https://github.com/Rajamr550/Jenkins_Demo/actions/workflows/ci-cd.yml)

---

## 📁 Project Structure

```
Jenkins_Demo/
├── .github/
│   └── workflows/
│       └── ci-cd.yml            ← GitHub Actions pipeline
├── src/
│   ├── main/
│   │   ├── java/com/demo/
│   │   │   ├── JenkinsDemoApplication.java
│   │   │   └── controller/HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/demo/
│           ├── JenkinsDemoApplicationTests.java
│           └── controller/HelloControllerTest.java
├── Dockerfile                   ← Multi-stage Docker build
├── docker-compose.yml           ← Local Docker Compose
├── .dockerignore
├── .gitignore
├── Jenkinsfile                  ← Jenkins Pipeline (with Docker)
├── pom.xml
└── README.md
```

---

## 🚀 REST Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/hello` | Returns greeting message |
| GET | `/api/hello/{name}` | Returns personalized greeting |
| GET | `/api/version` | Returns app version & Java version |
| GET | `/actuator/health` | Health check (for CD pipelines) |

---

## ▶️ Run Locally (Maven)

```bash
mvn spring-boot:run
```
App starts at: **http://localhost:8080**

---

## 🐳 Run with Docker

### Build & run manually
```bash
# Build the image
docker build -t jenkins-demo:latest .

# Run the container
docker run -p 8080:8080 jenkins-demo:latest
```

### Run with Docker Compose (recommended)
```bash
# Start
docker-compose up -d

# View logs
docker-compose logs -f

# Stop
docker-compose down
```

### Pull from GitHub Container Registry
```bash
docker pull ghcr.io/rajamr550/jenkins_demo:latest
docker run -p 8080:8080 ghcr.io/rajamr550/jenkins_demo:latest
```

---

## 🧪 Run Tests

```bash
mvn test
```

---

## 📦 Build JAR

```bash
mvn clean package
```

Output: `target/jenkins-demo-1.0.0.jar`

---

## 🔧 Jenkins Pipeline Setup

### GitHub Actions (`.github/workflows/ci-cd.yml`)

Triggered on every **push** or **PR** to `main` / `develop`:

| Job | What it does |
|-----|-------------|
| 🔨 **Build & Test** | Compile → Test → Package → Upload JAR artifact |
| 🐳 **Docker Build & Push** | Build image → Push to `ghcr.io` (main branch only) |
| 🔥 **Smoke Test** | Pull image → Run container → Test all endpoints |

Docker image is published to:
```
ghcr.io/rajamr550/jenkins_demo:latest
ghcr.io/rajamr550/jenkins_demo:1.0.0
ghcr.io/rajamr550/jenkins_demo:sha-<commit>
```

### Jenkins Pipeline (`Jenkinsfile`)

| Stage | What it does |
|-------|-------------|
| Checkout | Pulls source code via `checkout scm` |
| Build | `mvn clean compile` |
| Test | `mvn test` + JUnit report |
| Package | `mvn package` + archives JAR |
| Docker Build | `docker build` — tags `:<version>-<build>` and `:latest` |
| Docker Push | Pushes both tags to **Docker Hub** |
| Verify | Inspects pushed image |

#### Jenkins Prerequisites

1. Install **Jenkins** and configure:
   - JDK tool named **`JDK-21`**
   - Maven tool named **`Maven-3`**
   - Docker installed on the Jenkins agent

2. Add a **Docker Hub** credential in Jenkins:
   - Go to **Manage Jenkins → Credentials**
   - Add a "Username with password" credential
   - Set ID to: `docker-hub-credentials`

3. Create a new **Pipeline** job in Jenkins.

4. Set **Pipeline script from SCM** → point to this repo.

---

## 🐳 Dockerfile Details

Multi-stage build for minimal final image size:

- **Stage 1 (builder):** `maven:3.9.6-eclipse-temurin-21-alpine` — compiles and packages
- **Stage 2 (runtime):** `eclipse-temurin:21-jre-alpine` — lean JRE only, non-root user

---

## ✅ Requirements

| Tool | Version |
|------|---------|
| Java | 21 (JDK) |
| Maven | 3.8+ |
| Docker | 20+ |
| Jenkins | 2.400+ (for the Jenkins pipeline) |
