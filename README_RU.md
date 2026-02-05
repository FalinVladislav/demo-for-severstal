# 🐾 Ветеринарная Клиника - Приложение управления

Полнофункциональное веб-приложение для управления ветеринарной клиникой на Java Spring Boot.

## Описание

Приложение предоставляет комплексное решение для управления:
- **Пациентами** - регистрация и управление животными
- **Приемами** - запись животных к ветеринарам
- **Медицинскими карточками** - полная история лечения каждого пациента

## Архитектура базы данных

### Сущности (Entity)

#### 1. Patient (Пациент)
```
Таблица: patients
- id (PK)
- name (имя животного)
- species (вид животного)
- breed (порода)
- age (возраст)
- ownerName (ФИО владельца)
- ownerPhone (телефон владельца)
- ownerEmail (email владельца)
- registrationDate (дата регистрации)
- notes (примечания)
```

#### 2. Appointment (Прием)
```
Таблица: appointments
- id (PK)
- patient_id (FK -> Patient)
- veterinarian (ФИО ветеринара)
- appointmentDate (дата приема)
- appointmentTime (время приема)
- status (статус: SCHEDULED, COMPLETED, CANCELLED)
- notes (примечания)
- created_at (дата создания)
```

#### 3. MedicalRecord (Медицинская карточка)
```
Таблица: medical_records
- id (PK)
- patient_id (FK -> Patient)
- appointment_id (FK -> Appointment)
- recordDate (дата записи)
- veterinarian (ФИО ветеринара)
- diagnosis (диагноз)
- treatment (назначенное лечение)
- prescription (рецепт)
- examNotes (заметки об осмотре)
- recordType (тип записи: CONSULTATION, PROCEDURE, VACCINATION, SURGERY, DENTAL, FOLLOW_UP)
- created_at (дата создания)
```

## Диаграмма связей

```
Patient (1) -----> (*) Appointment
   |                       |
   |                       |
   +----> (*) MedicalRecord <------+
```

## Технологический стек

- **Spring Boot 4.0.2** - фреймворк
- **Spring Data JPA** - работа с БД
- **Hibernate** - ORM
- **H2 Database** - встроенная БД (для разработки)
- **Thymeleaf** - шаблонизация HTML
- **Lombok** - уменьшение boilerplate кода
- **Java 17** - язык программирования

## Структура проекта

```
src/
├── main/
│   ├── java/com/testProject/demo/
│   │   ├── SeverstalApplication.java (основной класс)
│   │   ├── model/
│   │   │   ├── Patient.java
│   │   │   ├── Appointment.java
│   │   │   ├── AppointmentStatus.java
│   │   │   ├── MedicalRecord.java
│   │   │   └── RecordType.java
│   │   ├── repository/
│   │   │   ├── PatientRepository.java
│   │   │   ├── AppointmentRepository.java
│   │   │   └── MedicalRecordRepository.java
│   │   ├── service/
│   │   │   ├── PatientService.java
│   │   │   ├── AppointmentService.java
│   │   │   └── MedicalRecordService.java
│   │   └── controller/
│   │       ├── ViewController.java (HTML интерфейс)
│   │       ├── PatientController.java (REST API)
│   │       ├── AppointmentController.java (REST API)
│   │       └── MedicalRecordController.java (REST API)
│   └── resources/
│       ├── application.properties (конфигурация)
│       └── templates/
│           └── index.html (веб-интерфейс)
```

## REST API Endpoints

### Пациенты

| Метод | Endpoint | Описание |
|-------|----------|---------|
| GET | `/api/patients` | Получить всех пациентов |
| GET | `/api/patients/{id}` | Получить пациента по ID |
| POST | `/api/patients` | Создать нового пациента |
| PUT | `/api/patients/{id}` | Обновить пациента |
| DELETE | `/api/patients/{id}` | Удалить пациента |
| GET | `/api/patients/search/name?name=` | Поиск по имени |
| GET | `/api/patients/search/owner?ownerName=` | Поиск по владельцу |
| GET | `/api/patients/search/species?species=` | Поиск по виду |

### Приемы

| Метод | Endpoint | Описание |
|-------|----------|---------|
| GET | `/api/appointments` | Получить все приемы |
| GET | `/api/appointments/{id}` | Получить прием по ID |
| POST | `/api/appointments` | Создать новый прием |
| PUT | `/api/appointments/{id}` | Обновить прием |
| DELETE | `/api/appointments/{id}` | Удалить прием |
| GET | `/api/appointments/patient/{patientId}` | Приемы пациента |
| GET | `/api/appointments/date/{date}` | Приемы по дате |
| GET | `/api/appointments/veterinarian/{name}` | Приемы врача |
| GET | `/api/appointments/status/{status}` | Приемы по статусу |
| PUT | `/api/appointments/{id}/complete` | Завершить прием |
| PUT | `/api/appointments/{id}/cancel` | Отменить прием |

### Медицинские карточки

| Метод | Endpoint | Описание |
|-------|----------|---------|
| GET | `/api/medical-records` | Получить все записи |
| GET | `/api/medical-records/{id}` | Получить запись по ID |
| POST | `/api/medical-records` | Создать новую запись |
| PUT | `/api/medical-records/{id}` | Обновить запись |
| DELETE | `/api/medical-records/{id}` | Удалить запись |
| GET | `/api/medical-records/patient/{patientId}` | Записи пациента |
| GET | `/api/medical-records/type/{type}` | Записи по типу |
| GET | `/api/medical-records/veterinarian/{name}` | Записи врача |
| GET | `/api/medical-records/date-range?startDate=&endDate=` | Записи за период |

## Запуск приложения

### Требования
- Java 17+
- Gradle 7.0+

### Сборка и запуск

```bash
# Перейти в директорию проекта
cd "c:\VLAD\Programs\Spring boot\demo for severstal"

# Сборка проекта
.\gradlew.bat build

# Запуск приложения
.\gradlew.bat bootRun
```

Приложение будет доступно по адресу: http://localhost:8080

## Использование

### Веб-интерфейс

1. **Главная страница** - статистика и информация о системе
2. **Пациенты** - управление животными (добавление, редактирование, удаление, поиск)
3. **Приемы** - запись животных к врачам
4. **Медицинские карточки** - ведение истории лечения

### Примеры API запросов

#### Создание пациента
```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Барсик",
    "species": "Кот",
    "breed": "Сибирский",
    "age": 3,
    "ownerName": "Иван Петров",
    "ownerPhone": "+7 (999) 123-45-67",
    "ownerEmail": "ivan@example.com",
    "notes": "Аллергия на рыбу"
  }'
```

#### Создание приема
```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "veterinarian": "Dr. Смирнов",
    "appointmentDate": "2024-02-15",
    "appointmentTime": "10:30",
    "status": "SCHEDULED",
    "notes": "Плановая вакцинация"
  }'
```

#### Создание медицинской записи
```bash
curl -X POST http://localhost:8080/api/medical-records \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "recordDate": "2024-02-14",
    "veterinarian": "Dr. Смирнов",
    "diagnosis": "Здоров",
    "treatment": "Профилактический осмотр",
    "recordType": "CONSULTATION"
  }'
```

## Функциональность

### CRUD операции
-  Create - создание новых записей
-  Read - получение и поиск записей
-  Update - редактирование записей
-  Delete - удаление записей

### Дополнительные функции
-  Полная история лечения каждого пациента
-  Управление расписанием приемов
-  Поиск по различным критериям
-  Статистика системы
-  Адаптивный веб-интерфейс

## Объектная модель

Приложение использует многоуровневую архитектуру:

1. **Model Layer** - Entity классы с аннотациями JPA
2. **Repository Layer** - интерфейсы для работы с БД
3. **Service Layer** - бизнес-логика
4. **Controller Layer** - REST API и веб-интерфейс

## Развертывание

### Для производства
```bash
# Сборка JAR
.\gradlew.bat clean build

# Запуск JAR
java -jar build/libs/demo-*.jar
```

### База данных
По умолчанию используется H2 in-memory БД. Для использования другой БД (PostgreSQL, MySQL) обновите `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vet_clinic
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

