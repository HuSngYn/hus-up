# Hu's Up

개인 블로그 제작 프로젝트

## Project Status

현재 MVP 개발 진행 중

**SDLC**

- [x] Project Planning
- [x] Requirements Analysis
- [x] System Design
- [ ] Implementation
- [ ] Testing
- [ ] Deployment
- [ ] Maintenance

## Architecture

백엔드는 Modular Monolith 아키텍처를 기반으로 구성.

상세 아키텍처 및 기술 선정 근거는 [Docs](./Docs)에서 확인.

## Tech Stack

### Backend

| Technology | Version |
| --- | --- |
| Kotlin | 2.4.21 |
| Java | 25 LTS |
| Spring Boot | 4.2.1 |
| Gradle | 9.9.4 |
| PostgreSQL | 18.7 |

- Spring MVC
- Spring Data JPA
- Spring Security
- Spring Boot Actuator
- Flyway

### Frontend

| Technology | Version |
| --- | --- |
| Node.js | 26 LTS |
| Next.js | 16.5.2 |
| React | |
| TypeScript | |

- App Router
- npm

### Development & Testing

- Docker / Docker Compose
- JUnit
- Testcontainers
- JaCoCo
- ktlint
- ESLint
- Prettier

## Getting Started

### Prerequisites

- JDK 25
- Node.js 26
- npm
- Docker
- Docker Compose

### 1. Clone Repository

```bash
git clone git@github.com:HuSngYn/hus-up.git
cd hus-up
```

### 2. Configure Environment Variables

```bash
cp .env.example .env
```

`.env` 파일에 로컬 데이터베이스 접속 정보를 설정

```dotenv
POSTGRES_DB=husup
POSTGRES_USER=husup
POSTGRES_PASSWORD=
```

`POSTGRES_PASSWORD`에 로컬 개발용 비밀번호를 설정

### 3. Start Database

```bash
docker compose up -d
docker compose ps
```

### 4. Start Backend

```bash
cd backend

set -a
source ../.env
set +a

SPRING_PROFILES_ACTIVE=local ./gradlew bootRun
```

IntelliJ IDEA를 사용하는 경우 `local` 프로파일을 활성화하고 프로젝트 루트의 `.env` 파일을 실행 환경변수로 지정합니다.

### 5. Start Frontend

별도의 터미널에서 프로젝트 루트를 기준으로 실행

```bash
cd frontend

nvm use
npm ci
cp .env.example .env.local
npm run dev
```

### Local Endpoints

| Service | Address |
| --- | --- |
| Frontend | http://localhost:3000 |
| Backend | http://localhost:8080 |
| PostgreSQL | localhost:5432 |
| Health Check | http://localhost:8080/actuator/health |

## Build & Test

### Backend

```bash
./gradlew build
./gradlew test
./gradlew ktlintCheck
```

코드 포매팅:

```bash
./gradlew ktlintFormat
```

테스트 리포트:

- JUnit: `build/reports/tests/test/index.html`
- JaCoCo: `build/reports/jacoco/test/html/index.html`

Testcontainers 기반 통합 테스트 실행 시 Docker 필요

### Frontend

```bash
npm run build
npm run lint
npm run format:check
```

코드 포매팅:

```bash
npm run format
```

## Documentation

프로젝트 요구사항, 상세 설계 문서는 `Docs/` 디렉터리에서 관리

- Project Planning
- Requirements Specification
- Architecture Design
- Architecture Decision Records (ADR)
- Detailed Design

## Author

Huseong Yoon

- GitHub: [@HuSngYn](https://github.com/HuSngYn)