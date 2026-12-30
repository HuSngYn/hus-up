---
Project Name: Hu's Up
Version: v0.1
Status: Draft
Created: 2026-12-29
Updated: 2026-12-30
---
# Technology Stack

## 1. Frontend

| Category | Technology | Phase | Status |
|---|---|---|---|
| Language | TypeScript | MVP | Accepted |
| UI Library | React | MVP | Accepted |
| Framework | Next.js (App Router) | MVP | Accepted |
| Build Tool | npm | MVP | Accepted |
| Rendering | SSR / Static Rendering / CSR | MVP | Accepted |
| Styling | TBD | MVP | Pending |
| State Management | React State / URL State | MVP | Accepted |
| Markdown Editor | TBD | MVP | Pending |
| Markdown Renderer | TBD | MVP | Pending |
| API Client | TBD | MVP | Pending |
| Testing | TBD | MVP | Pending |

## 2. Backend

| Category | Technology | Phase | Status |
|---|---|---|---|
| Language | Kotlin | MVP | Accepted |
| Framework | Spring Boot | MVP | Accepted |
| Build Tool | Gradle Kotlin DSL | MVP | Accepted |
| Architecture | Package-based Modular Monolith | MVP | Accepted |
| Internal Architecture | Layered Architecture | MVP | Accepted |
| API | REST / JSON | MVP | Accepted |
| Persistence | Spring Data JPA / Hibernate | MVP | Accepted |
| Query | JPQL / Native SQL | MVP | Accepted |
| Security | Spring Security | MVP | Accepted |
| Authentication | Session-based Authentication | MVP | Accepted |
| Session Storage | In-memory | MVP | Accepted |
| Password Hashing | Argon2id | MVP | Accepted |
| Database Migration | Flyway | MVP | Accepted |
| Concurrency Control | JPA Optimistic Locking | MVP | Accepted |
| API Specification | OpenAPI | MVP | Accepted |
| Unit Testing | JUnit Jupiter / MockK | MVP | Accepted |
| Integration Testing | Spring Boot Test / Testcontainers | MVP | Accepted |
| API Testing | MockMvc | MVP | Accepted |
| Test Coverage | JaCoCo | MVP | Accepted |

## 3. Infrastructure

| Category | Technology | Phase | Status |
|---|---|---|---|
| Cloud Provider | AWS | MVP | Accepted |
| Infrastructure Model | Hybrid | MVP | Accepted |
| Compute | Amazon EC2 | MVP | Accepted |
| Operating System | Ubuntu Server LTS | MVP | Accepted |
| Database | PostgreSQL | MVP | Accepted |
| Block Storage | Amazon EBS | MVP | Accepted |
| Object Storage | Amazon S3 | MVP | Accepted |
| Container Runtime | Docker | MVP | Accepted |
| Container Management | Docker Compose | MVP | Accepted |
| Container Registry | Amazon ECR | MVP | Accepted |
| Reverse Proxy | NGINX | MVP | Accepted |
| Network | Amazon VPC | MVP | Accepted |
| DNS | Amazon Route 53 | MVP | Accepted |
| TLS Certificate | Let's Encrypt / Certbot | MVP | Accepted |
| Access Control | AWS IAM / STS | MVP | Accepted |
| Remote Management | AWS Systems Manager | MVP | Accepted |
| Secrets Management | SSM Parameter Store | MVP | Accepted |
| Managed Database | Amazon RDS | Target | Preferred |
| Load Balancer | Application Load Balancer | Target | Preferred |

## 4. DevOps & Operations

| Category | Technology | Phase | Status |
|---|---|---|---|
| Deployment | Docker Compose | MVP | Accepted |
| Health Check | Spring Boot Actuator | MVP | Accepted |
| Availability Monitoring | External HTTP Monitoring | MVP | Pending |
| Logging | Application / Docker Logging | MVP | Accepted |
| Database Backup | pg_dump | MVP | Accepted |
| Backup Storage | Amazon S3 | MVP | Accepted |
| Job Scheduling | systemd Timer | MVP | Accepted |
| Cost Management | AWS Budgets | MVP | Accepted |
| CI/CD | GitHub Actions | Target | Preferred |
| CI/CD Authentication | OIDC | Target | Preferred |
| Metrics Collection | Prometheus | Target | Preferred |
| Infrastructure Metrics | Node Exporter / cAdvisor | Target | Preferred |
| Application Metrics | Micrometer | Target | Preferred |
| Database Metrics | PostgreSQL Exporter | Target | Preferred |
| Cloud Metrics | Amazon CloudWatch | Target | Preferred |
| Visualization | Grafana | Target | Preferred |
| Log Aggregation | Loki | Target | Preferred |
| Alerting | Alertmanager | Target | Preferred |
| Distributed Tracing | OpenTelemetry | Target | Preferred |
| Trace Backend | TBD | Target | Pending |
| Infrastructure as Code | Terraform | Target | Preferred |
| Instance Initialization | cloud-init | Target | Preferred |
| Load Testing | TBD | MVP | Pending |

## 5. Development & Project Management

| Category | Technology | Status |
|---|---|---|
| Version Control | Git | Accepted |
| Repository | GitHub | Accepted |
| Project Management | GitHub Projects | Accepted |
| Issue Tracking | GitHub Issues | Accepted |
| Documentation | Obsidian / Markdown | Accepted |
| Diagram | Mermaid | Accepted |
| UI Design | Figma | Accepted |

## 6. Technology Selection Policy

- 시스템 아키텍처에 영향을 미치는 기술 선정은 관련 ADR 및 DES 문서를 참조한다.
- 세부 라이브러리 및 운영 기술은 해당 영역의 구현 과정에서 선정할 수 있다.
- 구체적인 기술 버전은 개발 환경 구성 단계에서 호환성을 고려하여 결정한다.
- 기술 선정 및 변경 결과를 본 문서에 반영한다.
- Target 기술은 MVP의 필수 구현 범위에 포함하지 않는다.
- 성능 및 운영 요구사항이 검증되지 않은 기술의 도입을 지양한다.

## 7. Status Definition

| Status    | Description |
| --------- | ----------- |
| Accepted  | 적용 기술로 선정   |
| Preferred | 우선 검토할 기술   |
| Pending   | 세부 기술 선정 필요 |