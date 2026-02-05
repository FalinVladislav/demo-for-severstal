# Инструкция по установке и запуску - Ветеринарная Клиника

## Системные требования

- **Java Development Kit (JDK)**: 17 или выше
- **Gradle**: 7.0 или выше (включен в проект - `gradlew.bat`)
- **RAM**: минимум 512 MB
- **Диск**: 500 MB свободного места

## Стек технологий

- Spring Boot 4.0.2
- Spring Data JPA
- Hibernate ORM
- H2 Database (встроенная база данных)
- Thymeleaf (шаблонизация)
- Lombok (автоматизация кода)

## Установка и запуск

### Вариант 1: Использование Gradle (Рекомендуется)

#### Шаг 1: Перейдите в директорию проекта
```powershell
cd "c:\VLAD\Programs\Spring boot\demo for severstal"
```

#### Шаг 2: Сборка проекта
```powershell
.\gradlew.bat build
```

После завершения сборки JAR файл будет создан в `build/libs/demo-*.jar`

#### Шаг 3: Запуск приложения
```powershell
.\gradlew.bat bootRun
```

**Альтернативно - запуск JAR:**
```powershell
java -jar build/libs/demo-*.jar
```

### Вариант 2: Использование IDE (IntelliJ IDEA, Eclipse, VS Code)

#### IntelliJ IDEA
1. Откройте проект в IntelliJ IDEA
2. Нажмите `File → Open` и выберите папку проекта
3. IntelliJ автоматически узнает Gradle проект
4. Откройте `SeverstalApplication.java`
5. Нажмите зеленую кнопку запуска или `Shift+F10`

#### VS Code
1. Установите расширение "Extension Pack for Java"
2. Откройте папку проекта
3. Откройте `SeverstalApplication.java`
4. Нажмите на "Run" над методом main

## Проверка установки

### Запуск успешен, если вы видите:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 
Started SeverstalApplication in X.XXX seconds (JVM running for X.XXX)
```

### Проверка доступности приложения
Откройте браузер и перейдите по адресу:
```
http://localhost:8080
```

Вы должны увидеть главную страницу приложения "Ветеринарная Клиника"

## Первые шаги

### 1. Добавление первого пациента
1. Нажмите вкладку "Пациенты"
2. Заполните форму "Добавить нового пациента":
   - Имя животного: Барсик
   - Вид: Кот
   - Порода: Сибирский
   - Возраст: 3
   - ФИО владельца: Иван Петров
   - Телефон: +7 (999) 123-45-67
   - Email: ivan@example.com
3. Нажмите "Добавить пациента"

### 2. Запись на прием
1. Нажмите вкладку "Приемы"
2. Выберите пациента из выпадающего списка
3. Введите имя ветеринара
4. Выберите дату и время приема
5. Нажмите "Записать на прием"

### 3. Добавление медицинской записи
1. Нажмите вкладку "Медицинские карточки"
2. Выберите пациента
3. Выберите тип записи (консультация, процедура и т.д.)
4. Заполните диагноз, лечение и рецепт
5. Нажмите "Добавить запись"

## REST API

### Тестирование API

#### Используя curl

**Получить всех пациентов:**
```bash
curl -X GET http://localhost:8080/api/patients
```

**Создать пациента:**
```bash
curl -X POST http://localhost:8080/api/patients ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Мурзик\",\"species\":\"Кот\",\"breed\":\"Рыжий\",\"age\":2,\"ownerName\":\"Иван\",\"ownerPhone\":\"+7(999)123-45-67\",\"ownerEmail\":\"ivan@example.com\"}"
```

#### Используя Postman

1. Откройте Postman
2. Создайте новый запрос
3. Установите метод: GET, POST, PUT, DELETE
4. URL: http://localhost:8080/api/patients (или другой endpoint)
5. Для POST/PUT установите Headers:
   - Content-Type: application/json
6. Для POST/PUT добавьте JSON в Body

## Конфигурация

### application.properties

Файл расположен в `src/main/resources/application.properties`

```properties
# Название приложения
spring.application.name=Severstal

# Конфигурация БД H2
spring.datasource.url=jdbc:h2:mem:veterinarydb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 Console (веб-интерфейс БД)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false

# Логирование
logging.level.root=INFO
logging.level.com.testProject.demo=DEBUG
```

### Смена порта
Добавьте в `application.properties`:
```properties
server.port=8081
```

### Смена базы данных на PostgreSQL

1. Добавьте драйвер в `build.gradle`:
```groovy
implementation 'org.postgresql:postgresql:42.6.0'
```

2. Обновите `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vet_clinic
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

3. Пересоберите проект:
```bash
.\gradlew.bat build
```

## Решение проблем

### Ошибка: "Port 8080 is already in use"
**Решение:** Измените порт в `application.properties`:
```properties
server.port=8081
```

### Ошибка: "Java not found"
**Решение:** Установите JDK 17:
1. Скачайте с https://www.oracle.com/java/technologies/downloads/
2. Установите JDK
3. Добавьте JAVA_HOME в переменные окружения

### Медленная сборка Gradle
**Решение:** Очистите кэш:
```bash
.\gradlew.bat clean build
```

### Ошибка при запуске: "Could not find or load main class"
**Решение:**
```bash
.\gradlew.bat clean build
java -jar build/libs/demo-*.jar
```

### База данных пуста после перезапуска
**Это нормально** - H2 in-memory БД очищается при перезапуске. Данные хранятся только во время работы приложения.
Для сохранения данных используйте файловую БД или PostgreSQL.

## Структура директорий

```
demo for severstal/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/testProject/demo/
│   │   │       ├── SeverstalApplication.java
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       └── model/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           └── index.html
│   └── test/
│       └── java/
├── build/
│   └── libs/
│       └── demo-*.jar
├── gradle/
├── build.gradle
├── settings.gradle
├── gradlew.bat
└── README.md
```

## Развертывание на сервер

### Создание JAR для production

```bash
.\gradlew.bat build
```

JAR файл будет в `build/libs/demo-*.jar`

### Запуск на сервере

```bash
java -Dspring.profiles.active=prod \
     -Dserver.port=80 \
     -Xmx1024m \
     -Xms512m \
     -jar demo-*.jar
```

Параметры:
- `-Dspring.profiles.active=prod` - production профиль
- `-Dserver.port=80` - порт (требуется sudo на Linux)
- `-Xmx1024m` - максимум памяти (1GB)
- `-Xms512m` - начальная память (512MB)

## Мониторинг

### Просмотр логов
```bash
java -jar demo-*.jar > app.log 2>&1
```

### Проверка здоровья приложения
```bash
curl http://localhost:8080/
```

### H2 Console (веб-интерфейс БД)
```
http://localhost:8080/h2-console
```

Параметры подключения:
- JDBC URL: `jdbc:h2:mem:veterinarydb`
- User Name: `sa`
- Password: (оставить пусто)

## Обновление проекта

```bash
git pull origin main
.\gradlew.bat clean build
.\gradlew.bat bootRun
```

## Получение помощи

### Документация
- README_RU.md - общая информация
- DATABASE_SCHEMA_RU.md - схема БД
- API_DOCUMENTATION_RU.md - документация API

### Логирование отладки
Добавьте в `application.properties`:
```properties
logging.level.com.testProject.demo=DEBUG
logging.level.org.springframework.web=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

---

**Версия**: 1.0.0  
**Последнее обновление**: Февраль 2026
