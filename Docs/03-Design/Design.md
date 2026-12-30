# 산출물
- [[DES-001]]: System Architecture Design
- [[DES-002]]
- [[DES-003]]
- [[DES-004]]
- [[DES-005]]
- [[DES-006]]
- [[DES-007]]
- [[DES-008]]
- [[DES-009]]
- [[DES-010]]

# 로드맵

- [x] 시스템 아키텍처 설계: DES-001
- [x] 기술 스택 선정
- [ ] 도메인 모델 설계
- [ ] 데이터베이스 설계
- [ ] API 설계
- [ ] 백엔드 상세 설계
- [ ] UI/UX 및 FE 설계
- [ ] 보안 설계
- [ ] 인프라 및 네트워크 설계
- [ ] 배포 및 운영 설계
- [ ] 설계 검토 및 추적성 검증

# 각 DES 산출물의 상세 범위
## [[DES-001]]: System Architecture Design

> 시스템 전체가 어떤 구조로 구성되는가?

|주요 작성 항목|산출물|
|---|---|
|Architectural Drivers|아키텍처 판단 기준|
|Architecture Principles|설계 원칙|
|System Context|C4 Level 1|
|Logical Architecture|C4 Level 2|
|Component Responsibilities|구성 요소별 책임|
|Communication Architecture|구성 요소 간 통신 구조|
|Physical Architecture|상위 수준 배포 구조|
|Architecture Evolution|아키텍처 발전 방향|
|Architecture Validation|아키텍처 요구사항 충족 검토|
시스템 전체를 조망하는 최상위 설계 문서

## [[DES-002]]: Domain Model Design

> 서비스가 다루는 비즈니스 개념과 규칙은 어떻게 구성되는가?

|주요 작성 항목|산출물|
|---|---|
|Domain Analysis|도메인 분석|
|Domain Boundary|도메인 및 모듈 경계|
|Domain Model|도메인 모델 다이어그램|
|Entity & Value Object|객체 정의|
|Domain Relationships|도메인 간 관계|
|Domain Lifecycle|상태 전이 다이어그램|
|Business Rule Mapping|비즈니스 규칙 매핑|

## [[DES-003]]: Database Design

> 도메인 데이터를 어떻게 저장하고 관리할 것인가

|주요 작성 항목|산출물|
|---|---|
|Conceptual Data Model|개념 데이터 모델|
|Logical Data Model|논리 ERD|
|Physical Data Model|물리 ERD|
|Table Specification|테이블 명세|
|Constraints|PK, FK, Unique, Check|
|Index Strategy|인덱스 설계|
|Transaction Strategy|트랜잭션 및 동시성 제어|
|Migration Strategy|스키마 변경 관리|
|Data Lifecycle|삭제 및 보존 정책|
DES-002가 비즈니스 관점이라면 DES-003은 데이터 저장 관점. 도메인 객체와 데이터베이스 테이블이 반드시 일대일 대응할 필요은 없음.

## DES-004: API Design

> 클라이언트와 서버가 어떠한 인터페이스로 통신하는가

|주요 작성 항목|산출물|
|---|---|
|API Design Principles|API 설계 규칙|
|Endpoint Catalog|API 목록|
|Request & Response|요청·응답 명세|
|Error Handling|오류 응답 규격|
|Pagination & Filtering|페이지네이션 및 필터링 규칙|
|Authentication & Authorization|API 접근 권한|
|Versioning|API 버전 관리 정책|
|API Specification|OpenAPI 명세|
## DES-005: Backend Design

> 백엔드 어플리케이션을 코드 수준에서 어떻게 구성하는가

|주요 작성 항목|산출물|
|---|---|
|Internal Architecture|Layered, Hexagonal 등 내부 구조|
|Package Structure|Kotlin 패키지 구조|
|Module Design|모듈별 내부 구성|
|Dependency Rules|모듈 및 계층 간 의존성 규칙|
|Component Design|필요한 범위의 C4 Level 3|
|Application Flow|주요 기능 시퀀스 다이어그램|
|Exception Handling|예외 처리 구조|
|Configuration|애플리케이션 설정 관리|
|Testing Strategy|백엔드 테스트 구조|
## DES-006: Frontend & UX/UI Design

> 사용자가 어떤 화면을 이용하며, 프론트엔드는 어떻게 구성되는가

|주요 작성 항목|산출물|
|---|---|
|Information Architecture|정보 구조 및 사이트맵|
|User Flow|사용자 흐름|
|Wireframe|화면 와이어프레임|
|UI Design|Figma 화면 설계|
|Design System|색상, 타이포그래피, 컴포넌트|
|Routing Structure|Next.js 라우팅 구조|
|Rendering Strategy|SSR, SSG, ISR, CSR 적용 범위|
|State Management|상태 관리 전략|
|Component Architecture|프론트엔드 컴포넌트 구조|
|API Integration|백엔드 연동 구조|
|Accessibility|접근성 설계|
화면 자체는 Figma에서 관리, 해당 문서에서는 설계 원칙과 기술 구조, Figma 산출물에 대한 참조만 관리

## [[DES-007]]: Security Design

> 시스템과 데이터를 어떻게 보호할 것인가

|주요 작성 항목|산출물|
|---|---|
|Threat Modeling|위협 모델|
|Trust Boundary|신뢰 경계 다이어그램|
|Authentication|인증 구조|
|Authorization|인가 및 접근 제어|
|Session Management|세션 관리|
|Data Protection|데이터 보호 및 암호화|
|Application Security|XSS, CSRF, SQL Injection 대응|
|Secrets Management|비밀정보 관리|
|Security Logging|보안 이벤트 기록|
|Security Validation|보안 검증 기준|
## DES-008: Infrastructure & Network Design

> 시스템을 어떤 인프라에서 실행할 것인가

|주요 작성 항목|산출물|
|---|---|
|Infrastructure Topology|인프라 구성도|
|Deployment Diagram|C4 Deployment Diagram|
|Environment Design|개발·테스트·운영 환경 구성|
|Compute Resources|컴퓨팅 자원 설계|
|Network Architecture|네트워크 구성도|
|DNS & TLS|도메인 및 인증서 구성|
|Firewall & Access Control|네트워크 접근 제어|
|Storage Architecture|스토리지 구성|
|Capacity Planning|자원 용량 계획|
|Cost Estimation|예상 운영 비용|
|Infrastructure Evolution|하이브리드 클라우드 전환 방향|
어쩌면 이번 프로젝트 목적 상 가장 중요한 산출물

## DES-009: Deployment & Operations Design

> 구축된 시스템을 어떻게 배포하고 안정적으로 운영할 것인가

|주요 작성 항목|산출물|
|---|---|
|Build Strategy|빌드 구조|
|CI/CD Architecture|파이프라인 설계|
|Artifact Management|빌드 산출물 관리|
|Deployment Strategy|배포 전략|
|Rollback Strategy|롤백 전략|
|Observability|Metrics, Logs, Traces 설계|
|Monitoring & Alerting|모니터링 및 알림 설계|
|Backup & Recovery|백업 및 복구 설계|
|Availability Strategy|가용성 확보 전략|
|Incident Management|장애 대응 체계|
|IaC Strategy|인프라 코드 관리 전략|
008이 어떤 환경을 구성할 것인가 라면, 009는 그 환경을 어떻게 운영할 것인가.
이후 DEP, OPS 문서와도 구분해야 함. 해당 문서들은 실제 구현된 배포 절차 및 운영 매뉴얼에 해당함.

## DES-010: Architecture & Design Review

> 설계 결과가 기존 요구사항을 충족하는가?

|주요 작성 항목|산출물|
|---|---|
|Design Completeness|설계 완전성 검토|
|Requirements Coverage|요구사항 반영 여부|
|Architecture Consistency|설계 문서 간 일관성 검토|
|Quality Attribute Evaluation|비기능적 요구사항 충족 가능성|
|Risk Assessment|설계 단계 위험 검토|
|Open Issues|미해결 사항|
|Design Baseline|설계 베이스라인 확정|
|Approval|검토 및 승인 기록|
실제 성능이나 가용성 등 실제 측정이 필요한 항목은 설계 검토만으로 확정하지 않고, 이후 테스트 단계에서 검증하도록 연결