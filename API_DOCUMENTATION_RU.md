# API Documentation - Ветеринарная Клиника

## Базовый URL
```
http://localhost:8080/api
```

## Аутентификация
Текущая версия не требует аутентификации. Все endpoint'ы открыты.

## Формат ответов

### Успешный ответ
```json
{
  "id": 1,
  "name": "Барсик",
  "species": "Кот",
  ...
}
```

### Ошибка
HTTP статус: 4xx или 5xx

## Patient API

### GET /patients
Получить всех пациентов

**Пример запроса:**
```bash
curl -X GET http://localhost:8080/api/patients \
  -H "Accept: application/json"
```

**Пример ответа:**
```json
[
  {
    "id": 1,
    "name": "Барсик",
    "species": "Кот",
    "breed": "Сибирский",
    "age": 3,
    "ownerName": "Иван Петров",
    "ownerPhone": "+7 (999) 123-45-67",
    "ownerEmail": "ivan@example.com",
    "registrationDate": "2024-02-01",
    "notes": "Аллергия на рыбу"
  },
  {
    "id": 2,
    "name": "Мухтар",
    "species": "Собака",
    "breed": "Лабрадор",
    "age": 5,
    "ownerName": "Петр Иванов",
    "ownerPhone": "+7 (999) 987-65-43",
    "ownerEmail": "petr@example.com",
    "registrationDate": "2024-01-15",
    "notes": null
  }
]
```

---

### GET /patients/{id}
Получить конкретного пациента по ID

**Пример запроса:**
```bash
curl -X GET http://localhost:8080/api/patients/1 \
  -H "Accept: application/json"
```

**Пример ответа:** (как выше для одного объекта)

---

### POST /patients
Создать нового пациента

**Пример запроса:**
```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ася",
    "species": "Кот",
    "breed": "Персидский",
    "age": 2,
    "ownerName": "Анна Смирнова",
    "ownerPhone": "+7 (999) 555-66-77",
    "ownerEmail": "anna@example.com",
    "notes": "Требует особый уход шерсти"
  }'
```

**Обязательные поля:**
- name
- species
- breed
- age
- ownerName
- ownerPhone
- ownerEmail

**Опциональные поля:**
- notes

**Пример ответа (HTTP 201 Created):**
```json
{
  "id": 3,
  "name": "Ася",
  "species": "Кот",
  "breed": "Персидский",
  "age": 2,
  "ownerName": "Анна Смирнова",
  "ownerPhone": "+7 (999) 555-66-77",
  "ownerEmail": "anna@example.com",
  "registrationDate": "2024-02-04",
  "notes": "Требует особый уход шерсти"
}
```

---

### PUT /patients/{id}
Обновить пациента

**Пример запроса:**
```bash
curl -X PUT http://localhost:8080/api/patients/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Барсик Новый",
    "species": "Кот",
    "breed": "Сибирский",
    "age": 4,
    "ownerName": "Иван Петров",
    "ownerPhone": "+7 (999) 123-45-67",
    "ownerEmail": "ivan.new@example.com",
    "notes": "Аллергия на рыбу. Обновлено"
  }'
```

**Пример ответа:**
```json
{
  "id": 1,
  "name": "Барсик Новый",
  "species": "Кот",
  ...
}
```

---

### DELETE /patients/{id}
Удалить пациента

**Пример запроса:**
```bash
curl -X DELETE http://localhost:8080/api/patients/1
```

**Пример ответа:** HTTP 204 No Content

---

### GET /patients/search/name?name={name}
Поиск по имени животного

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/patients/search/name?name=Барсик" \
  -H "Accept: application/json"
```

**Примечание:** Поиск без учета регистра (case-insensitive), частичное совпадение

---

### GET /patients/search/owner?ownerName={name}
Поиск по имени владельца

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/patients/search/owner?ownerName=Иван" \
  -H "Accept: application/json"
```

---

### GET /patients/search/species?species={species}
Поиск по виду животного

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/patients/search/species?species=Кот" \
  -H "Accept: application/json"
```

---

## Appointment API

### GET /appointments
Получить все приемы

**Пример ответа:**
```json
[
  {
    "id": 1,
    "patient": {
      "id": 1,
      "name": "Барсик",
      "species": "Кот"
    },
    "veterinarian": "Dr. Смирнов",
    "appointmentDate": "2024-02-15",
    "appointmentTime": "10:30:00",
    "status": "SCHEDULED",
    "notes": "Плановая вакцинация",
    "createdAt": "2024-02-04"
  }
]
```

---

### POST /appointments
Создать новый прием

**Пример запроса:**
```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "veterinarian": "Dr. Смирнов",
    "appointmentDate": "2024-02-15",
    "appointmentTime": "14:30",
    "status": "SCHEDULED",
    "notes": "Плановая вакцинация"
  }'
```

**Обязательные поля:**
- patient (объект с id)
- veterinarian
- appointmentDate (формат: YYYY-MM-DD)
- appointmentTime (формат: HH:MM)

**Опциональные поля:**
- status (по умолчанию SCHEDULED)
- notes

**Допустимые статусы:**
- SCHEDULED (Запланирована)
- COMPLETED (Завершена)
- CANCELLED (Отменена)

---

### PUT /appointments/{id}
Обновить прием

**Пример запроса:**
```bash
curl -X PUT http://localhost:8080/api/appointments/1 \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "veterinarian": "Dr. Новиков",
    "appointmentDate": "2024-02-16",
    "appointmentTime": "15:00",
    "status": "SCHEDULED",
    "notes": "Перенесено на другой день"
  }'
```

---

### DELETE /appointments/{id}
Удалить прием

---

### GET /appointments/patient/{patientId}
Получить приемы пациента

**Пример запроса:**
```bash
curl -X GET http://localhost:8080/api/appointments/patient/1
```

---

### GET /appointments/date/{date}
Получить приемы на конкретную дату

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/appointments/date/2024-02-15"
```

---

### GET /appointments/veterinarian/{veterinarian}
Получить приемы врача

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/appointments/veterinarian/Dr.%20Смирнов"
```

---

### GET /appointments/status/{status}
Получить приемы по статусу

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/appointments/status/SCHEDULED"
```

---

### PUT /appointments/{id}/complete
Завершить прием

**Пример запроса:**
```bash
curl -X PUT http://localhost:8080/api/appointments/1/complete
```

**Описание:** Изменяет статус приема на COMPLETED

---

### PUT /appointments/{id}/cancel
Отменить прием

**Пример запроса:**
```bash
curl -X PUT http://localhost:8080/api/appointments/1/cancel
```

**Описание:** Изменяет статус приема на CANCELLED

---

## Medical Record API

### GET /medical-records
Получить все медицинские записи

**Пример ответа:**
```json
[
  {
    "id": 1,
    "patient": {
      "id": 1,
      "name": "Барсик"
    },
    "appointment": {
      "id": 1,
      "appointmentDate": "2024-02-15"
    },
    "recordDate": "2024-02-15",
    "veterinarian": "Dr. Смирнов",
    "diagnosis": "Здоров",
    "treatment": "Профилактический осмотр",
    "prescription": null,
    "examNotes": "Животное активное, без жалоб",
    "recordType": "CONSULTATION",
    "createdAt": "2024-02-15"
  }
]
```

---

### POST /medical-records
Создать новую медицинскую запись

**Пример запроса:**
```bash
curl -X POST http://localhost:8080/api/medical-records \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "appointment": {"id": 1},
    "recordDate": "2024-02-15",
    "veterinarian": "Dr. Смирнов",
    "diagnosis": "Стоматит",
    "treatment": "Применить мазь, антибиотики",
    "prescription": "Мазь 2 раза в день, 5 дней",
    "examNotes": "Воспаление десен",
    "recordType": "DENTAL"
  }'
```

**Обязательные поля:**
- patient (объект с id)
- recordDate (формат: YYYY-MM-DD)
- veterinarian
- recordType

**Опциональные поля:**
- appointment
- diagnosis
- treatment
- prescription
- examNotes

**Допустимые типы записей:**
- CONSULTATION (Консультация)
- PROCEDURE (Процедура)
- VACCINATION (Вакцинация)
- SURGERY (Операция)
- DENTAL (Стоматология)
- FOLLOW_UP (Повторный осмотр)

---

### PUT /medical-records/{id}
Обновить медицинскую запись

**Пример запроса:**
```bash
curl -X PUT http://localhost:8080/api/medical-records/1 \
  -H "Content-Type: application/json" \
  -d '{
    "patient": {"id": 1},
    "recordDate": "2024-02-15",
    "veterinarian": "Dr. Смирнов",
    "diagnosis": "Стоматит (обновлено)",
    "treatment": "Применить новую мазь, антибиотики",
    "prescription": "Новая мазь 3 раза в день, 7 дней",
    "examNotes": "Состояние улучшилось",
    "recordType": "FOLLOW_UP"
  }'
```

---

### DELETE /medical-records/{id}
Удалить медицинскую запись

---

### GET /medical-records/patient/{patientId}
Получить медицинскую историю пациента

**Пример запроса:**
```bash
curl -X GET http://localhost:8080/api/medical-records/patient/1
```

**Примечание:** Записи отсортированы по дате (новые сверху)

---

### GET /medical-records/type/{type}
Получить записи по типу

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/medical-records/type/VACCINATION"
```

---

### GET /medical-records/veterinarian/{veterinarian}
Получить записи врача

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/medical-records/veterinarian/Dr.%20Смирнов"
```

---

### GET /medical-records/date-range
Получить записи за период

**Параметры:**
- startDate (формат: YYYY-MM-DD)
- endDate (формат: YYYY-MM-DD)

**Пример запроса:**
```bash
curl -X GET "http://localhost:8080/api/medical-records/date-range?startDate=2024-02-01&endDate=2024-02-29"
```

---

## HTTP Статус Коды

| Код | Описание |
|-----|---------|
| 200 | OK - Успешно |
| 201 | Created - Ресурс создан |
| 204 | No Content - Удалено успешно |
| 400 | Bad Request - Неверный запрос |
| 404 | Not Found - Ресурс не найден |
| 500 | Internal Server Error - Ошибка сервера |

---

## Примеры интеграции

### JavaScript (fetch API)
```javascript
// Получить всех пациентов
fetch('/api/patients')
  .then(response => response.json())
  .then(data => console.log(data));

// Создать пациента
fetch('/api/patients', {
  method: 'POST',
  headers: {'Content-Type': 'application/json'},
  body: JSON.stringify({
    name: "Мурзик",
    species: "Кот",
    breed: "Рыжий",
    age: 1,
    ownerName: "Иван",
    ownerPhone: "+7 (999) 123-45-67",
    ownerEmail: "ivan@example.com"
  })
})
.then(response => response.json())
.then(data => console.log(data));
```

### Python (requests)
```python
import requests

# Получить всех пациентов
response = requests.get('http://localhost:8080/api/patients')
patients = response.json()

# Создать пациента
data = {
    "name": "Мурзик",
    "species": "Кот",
    "breed": "Рыжий",
    "age": 1,
    "ownerName": "Иван",
    "ownerPhone": "+7 (999) 123-45-67",
    "ownerEmail": "ivan@example.com"
}
response = requests.post('http://localhost:8080/api/patients', json=data)
new_patient = response.json()
```

### Java
```java
// Используя RestTemplate
RestTemplate restTemplate = new RestTemplate();

// GET запрос
Patient patient = restTemplate.getForObject(
  "http://localhost:8080/api/patients/1", Patient.class);

// POST запрос
Patient newPatient = new Patient();
newPatient.setName("Мурзик");
// ... установить остальные поля
Patient created = restTemplate.postForObject(
  "http://localhost:8080/api/patients", newPatient, Patient.class);
```

---

**Версия**: 1.0.0  
**Последнее обновление**: Февраль 2026
