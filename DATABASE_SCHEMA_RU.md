# Схема базы данных - Ветеринарная Клиника

## ER-диаграмма (Entity-Relationship Diagram)

```
┌─────────────────────────────────────────────────────────────────────┐
│                          PATIENTS (ПАЦИЕНТЫ)                       │
├─────────────────────────────────────────────────────────────────────┤
│ PK: id (BIGINT)                                                     │
├─────────────────────────────────────────────────────────────────────┤
│ - name (VARCHAR) - имя животного                                   │
│ - species (VARCHAR) - вид (кот, собака, и т.д.)                   │
│ - breed (VARCHAR) - порода                                         │
│ - age (INT) - возраст в годах                                      │
│ - ownerName (VARCHAR) - ФИО владельца                              │
│ - ownerPhone (VARCHAR) - телефон владельца                         │
│ - ownerEmail (VARCHAR) - email владельца                           │
│ - registrationDate (DATE) - дата регистрации                       │
│ - notes (TEXT) - примечания                                        │
└─────────────────────────────────────────────────────────────────────┘
              △                               △
              │ 1:N                           │ 1:N
              │                               │
         ┌────────────────────────────┐     └──────────────────────────┐
         │                            │                                │
         │                            │                                │
┌─────────────────────────────────────┐                    ┌──────────────────────────────────┐
│      APPOINTMENTS (ПРИЕМЫ)          │                    │  MEDICAL_RECORDS (ЗАПИСИ)       │
├─────────────────────────────────────┤                    ├──────────────────────────────────┤
│ PK: id (BIGINT)                     │                    │ PK: id (BIGINT)                  │
├─────────────────────────────────────┤                    ├──────────────────────────────────┤
│ FK: patient_id (BIGINT)             │                    │ FK: patient_id (BIGINT)          │
│ - veterinarian (VARCHAR)            │                    │ FK: appointment_id (BIGINT)      │
│ - appointmentDate (DATE)            │                    │ - recordDate (DATE)              │
│ - appointmentTime (TIME)            │                    │ - veterinarian (VARCHAR)         │
│ - status (VARCHAR) - ENUM           │                    │ - diagnosis (TEXT)               │
│   * SCHEDULED                       │                    │ - treatment (TEXT)               │
│   * COMPLETED                       │                    │ - prescription (TEXT)            │
│   * CANCELLED                       │                    │ - examNotes (TEXT)               │
│ - notes (TEXT)                      │                    │ - recordType (VARCHAR) - ENUM    │
│ - created_at (DATE)                 │                    │   * CONSULTATION                 │
│                                     │                    │   * PROCEDURE                    │
└─────────────────────────────────────┘                    │   * VACCINATION                  │
                                                            │   * SURGERY                      │
                                                            │   * DENTAL                       │
                                                            │   * FOLLOW_UP                    │
                                                            │ - created_at (DATE)             │
                                                            │                                  │
                                                            └──────────────────────────────────┘
```

## Отношения между таблицами

### 1. Patient ↔ Appointment (1:N)
- Один пациент может иметь множество приемов
- FK: `appointments.patient_id` → `patients.id`
- Действие при удалении: CASCADE

### 2. Patient ↔ MedicalRecord (1:N)
- Один пациент может иметь множество медицинских записей
- FK: `medical_records.patient_id` → `patients.id`
- Действие при удалении: CASCADE

### 3. Appointment ↔ MedicalRecord (1:N)
- Один прием может быть связан с одной или несколькими медицинскими записями
- FK: `medical_records.appointment_id` → `appointments.id`
- Действие при удалении: SET NULL

## SQL-скрипты для создания таблиц

### CREATE TABLE PATIENTS
```sql
CREATE TABLE patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    species VARCHAR(100) NOT NULL,
    breed VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    owner_name VARCHAR(255) NOT NULL,
    owner_phone VARCHAR(20) NOT NULL,
    owner_email VARCHAR(100) NOT NULL,
    registration_date DATE NOT NULL,
    notes TEXT
);

CREATE INDEX idx_patients_name ON patients(name);
CREATE INDEX idx_patients_species ON patients(species);
CREATE INDEX idx_patients_owner ON patients(owner_name);
```

### CREATE TABLE APPOINTMENTS
```sql
CREATE TABLE appointments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    veterinarian VARCHAR(255) NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status VARCHAR(50) NOT NULL CHECK(status IN ('SCHEDULED', 'COMPLETED', 'CANCELLED')),
    notes TEXT,
    created_at DATE NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
);

CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_appointments_status ON appointments(status);
CREATE INDEX idx_appointments_veterinarian ON appointments(veterinarian);
```

### CREATE TABLE MEDICAL_RECORDS
```sql
CREATE TABLE medical_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    appointment_id BIGINT,
    record_date DATE NOT NULL,
    veterinarian VARCHAR(255) NOT NULL,
    diagnosis TEXT,
    treatment TEXT,
    prescription TEXT,
    exam_notes TEXT,
    record_type VARCHAR(50) NOT NULL 
        CHECK(record_type IN ('CONSULTATION', 'PROCEDURE', 'VACCINATION', 'SURGERY', 'DENTAL', 'FOLLOW_UP')),
    created_at DATE NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (appointment_id) REFERENCES appointments(id) ON DELETE SET NULL
);

CREATE INDEX idx_medical_records_patient ON medical_records(patient_id);
CREATE INDEX idx_medical_records_date ON medical_records(record_date);
CREATE INDEX idx_medical_records_type ON medical_records(record_type);
CREATE INDEX idx_medical_records_veterinarian ON medical_records(veterinarian);
```

## Примеры типичных запросов

### Получить всех пациентов с их приемами
```sql
SELECT p.name, p.species, a.appointment_date, a.veterinarian
FROM patients p
LEFT JOIN appointments a ON p.id = a.patient_id
ORDER BY p.name, a.appointment_date;
```

### Получить медицинскую историю пациента
```sql
SELECT mr.record_date, mr.record_type, mr.veterinarian, mr.diagnosis, mr.treatment
FROM medical_records mr
WHERE mr.patient_id = 1
ORDER BY mr.record_date DESC;
```

### Получить приемы на определенную дату
```sql
SELECT p.name, p.species, a.appointment_time, a.veterinarian, a.status
FROM appointments a
JOIN patients p ON a.patient_id = p.id
WHERE a.appointment_date = '2024-02-15'
ORDER BY a.appointment_time;
```

### Получить все вакцинации пациента
```sql
SELECT mr.record_date, mr.veterinarian, mr.exam_notes
FROM medical_records mr
WHERE mr.patient_id = 1 AND mr.record_type = 'VACCINATION'
ORDER BY mr.record_date DESC;
```

### Получить статистику приемов по статусам
```sql
SELECT status, COUNT(*) as count
FROM appointments
WHERE appointment_date BETWEEN '2024-02-01' AND '2024-02-28'
GROUP BY status;
```

### Получить приемы, завершенные определенным врачом
```sql
SELECT p.name, a.appointment_date, a.appointment_time
FROM appointments a
JOIN patients p ON a.patient_id = p.id
WHERE a.veterinarian = 'Dr. Смирнов' AND a.status = 'COMPLETED'
ORDER BY a.appointment_date DESC;
```

## Ограничения и правила целостности

1. **NOT NULL ограничения**
   - Все основные поля пациента обязательны
   - Дата приема, время и статус обязательны
   - Врач в записи обязателен

2. **CHECK ограничения**
   - Статусы приемов: SCHEDULED, COMPLETED, CANCELLED
   - Типы медицинских записей: CONSULTATION, PROCEDURE, VACCINATION, SURGERY, DENTAL, FOLLOW_UP

3. **Каскадное удаление**
   - При удалении пациента удаляются все его приемы и медицинские записи
   - При удалении приема связанные медицинские записи получают NULL для appointment_id

4. **Уникальность**
   - ID первичный ключ (уникален автоматически)

## Оптимизация БД

### Индексы
- Индекс на `patients.name` для быстрого поиска
- Индекс на `appointments.patient_id` для получения приемов пациента
- Индекс на `appointments.appointment_date` для поиска по датам
- Индекс на `medical_records.patient_id` для получения истории
- Индекс на `medical_records.record_type` для фильтрации по типам

### Размер БД
- Небольшие текстовые поля для текущих данных
- TEXT поля для заметок и описаний (хранятся отдельно)
- DATE и TIME для дат (экономия памяти)

---


