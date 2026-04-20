---
name: general-fullstack-initializer
description: Generate a production-ready baseline fullstack project scaffold with Spring Boot 3.x backend and Vue 3 frontend. Use when the user asks to create/init scaffold/bootstrap a Spring Boot + Vue project, mentions monolith backend foundation, unified response/exception handling, MyBatis-Plus integration, or asks for Vue3 + Ant Design Vue + axios + OpenAPI frontend initialization.
---

# General Fullstack Initializer

## Purpose

Create a one-shot, runnable baseline for a monolithic backend + Vue frontend:

- Backend: Java 17, Spring Boot 3.x, Maven single-module, MyBatis-Plus, MySQL driver, Lombok, Validation, Web
- Frontend: Vue 3 + Ant Design Vue + axios interceptors + OpenAPI generated API client
- Architecture: layered backend (`controller` / `service` / `mapper` / `entity`) and independent `ai` package for future model features

## Trigger Scenarios

Apply this skill immediately when user intent is similar to:

- "帮我创建一个 Spring Boot 和 Vue 的前后端项目"
- "生成一个单体后端基础工程和 Vue 前端工程"
- "初始化 Spring Boot 3 + Vue3 脚手架"
- "搭一个通用 Java 后端基础项目，再配前端"

If intent is ambiguous (`vur`, `ane desing` typo), interpret as `Vue 3` + `Ant Design Vue` by default and continue.

Before any scaffold generation, ask user for project naming in required format.

## Default Technical Choices

Use these defaults unless user explicitly overrides:

- Java: `17`
- Spring Boot: `3.x` (prefer current stable in ecosystem context)
- Build: `Maven`, single-module monolith
- ORM: `MyBatis-Plus`
- DB driver: `MySQL`
- HTTP stack: `spring-boot-starter-web`
- Validation: `spring-boot-starter-validation`
- Boilerplate reduction: `Lombok`
- AI placeholder: `ai` package with Spring AI Alibaba integration extension points

Frontend defaults:

- `Vue 3` + `Vite`
- `Ant Design Vue`
- `axios` instance + request/response interceptors
- OpenAPI flow: backend serves `/v3/api-docs`; frontend uses generated client

## Mandatory First Question (Project Naming)

When this skill is invoked, the first response must ask for project names. Do not generate files before this question is answered.

Use this exact prompt style:

- `请输入项目名称，并按以下格式提供：`
- `- 前端项目：xxx-frontend`
- `- 后端项目：xxx-backend`

If user provides only one base name (for example `demo`), normalize to:

- frontend: `demo-frontend`
- backend: `demo-backend`

If user gives invalid names, ask once more and provide the same format example.

## Required Backend Output

Produce all of the following:

1. Spring Boot project skeleton (runnable)
2. `pom.xml` with required dependencies and plugin baseline
3. Unified response wrapper `BaseResponse<T>`
4. Error code + constants + utility baseline
5. Business exception + global exception handler
6. MyBatis-Plus base integration config
7. Layered package structure
8. `ai` package placeholder for model/prompt/agent/tool expansion
9. Example `controller` / `service` / `mapper` / `entity`
10. `application.yml` baseline with datasource and mybatis-plus config

## Required Frontend Output

Produce all of the following:

1. Vue 3 project skeleton
2. Ant Design Vue setup (global registration or app-level install)
3. axios wrapper with:
   - baseURL config
   - timeout
   - request interceptor (token injection placeholder)
   - response interceptor (unified backend response handling)
4. OpenAPI client integration:
   - generation command or config file
   - generated API folder
   - typed API usage example in a page/view

## Backend Directory Convention

Use this package layout (`com.example` can be replaced by user-provided group):

```text
src/main/java/com/example/
  MainApplication.java
  common/
    response/BaseResponse.java
    error/ErrorCode.java
    exception/BusinessException.java
    exception/GlobalExceptionHandler.java
    constant/CommonConstant.java
    util/ResultUtils.java
  config/
    MybatisPlusConfig.java
  controller/
    HealthController.java
    UserController.java
  service/
    UserService.java
    impl/UserServiceImpl.java
  mapper/
    UserMapper.java
  entity/
    User.java
  ai/
    model/
    prompt/
    agent/
    tool/
    AiFacade.java
```

## Backend Implementation Rules

### 1) Unified Response

`BaseResponse<T>` must include:

- `code` (int)
- `message` (string)
- `data` (generic payload)

Provide helper methods in `ResultUtils`:

- `success(data)`
- `success()`
- `error(code, message)`
- `error(ErrorCode)`

### 2) Unified Exception

Implement:

- `BusinessException` carrying business error code and message
- `GlobalExceptionHandler` with `@RestControllerAdvice`

Handler minimum coverage:

- `BusinessException`
- `MethodArgumentNotValidException`
- generic `Exception`

All handlers return `BaseResponse<?>`.

### 3) MyBatis-Plus Baseline

Include:

- mapper scan config
- pagination interceptor config (for future list APIs)
- sample mapper extending `BaseMapper<User>`

### 4) Example Domain

Create a minimal example `User` flow:

- `User` entity (id, username, createTime)
- `UserMapper`
- `UserService` + impl
- `UserController` with at least one read endpoint

### 5) AI Package Placeholder

`ai` package must exist even if no concrete model call is implemented.

Include `AiFacade` with TODO comments indicating extension points:

- model invocation
- prompt templates
- agent workflow
- tool calling

## application.yml Baseline Rules

Use YAML format with at least:

- `server.port`
- `spring.application.name`
- `spring.datasource` (url/username/password/driver-class-name placeholders)
- `mybatis-plus.configuration.map-underscore-to-camel-case`
- `mybatis-plus.global-config.db-config.id-type`

Keep secrets as placeholders, never hardcode real credentials.

## Frontend Implementation Rules

### 1) Stack

- Vue 3 + TypeScript preferred
- Ant Design Vue enabled
- Router optional but recommended

### 2) axios Wrapper

Create `src/utils/request.ts` (or equivalent):

- single axios instance
- request interceptor: add `Authorization` placeholder token
- response interceptor: parse `BaseResponse<T>`
  - success path: return `data`
  - failure path: throw UI-friendly error

### 3) OpenAPI Integration

Provide one workable path (choose one and execute):

- `openapi-typescript-codegen`
- or `@umijs/openapi`

Require:

- generation config file or package script
- command example
- generated API usage demo in one page

## Execution Workflow

Follow this sequence when invoked:

1. Ask user for project names in `xxx-frontend` and `xxx-backend` format (mandatory first step)
2. Confirm package name and ports
3. Initialize backend skeleton with dependencies and package layout
4. Implement common modules (response/exception/error/constant/util)
5. Integrate MyBatis-Plus and sample user flow
6. Add `ai` placeholder package and façade
7. Write `application.yml`
8. Initialize frontend (Vue3 + Ant Design Vue)
9. Add axios interceptors and unified response handling
10. Configure OpenAPI generation and sample call
11. Run quick validation commands and report output paths

## Output Style

When executing this skill, provide:

1. Created file tree (backend + frontend key files only)
2. Key dependency summary
3. Run commands:
   - backend: `mvn spring-boot:run`
   - frontend: `npm install && npm run dev`
4. Next-step suggestions:
   - configure real DB
   - generate full APIs from OpenAPI
   - implement first business module

## Guardrails

- Prefer practical defaults over repeated confirmation questions.
- Project naming question is required and cannot be skipped.
- Do not skip core foundation pieces (response/exception/layering).
- Keep naming consistent and concise.
- Ensure generated code compiles conceptually (imports/dependencies aligned).
- If user requests only backend or only frontend, generate requested side only while preserving conventions.
