# Response Template

Шаблон для лабораторної роботи з `API response`:
- Java 17 + Maven;
- сервіс `ItemResponseService` для кейсів `getById`, `getAll`, `update`;
- 7 тестів (5 обов'язкових + 2 додаткових).

## Структура

- `src/main/java/ua/chnu/response/model/ApiResponse.java` - універсальна модель відповіді (`statusCode`, `success`, `errorMessage`, `data`).
- `src/main/java/ua/chnu/response/model/Item.java` - модель сутності `Item`.
- `src/main/java/ua/chnu/response/service/ItemStore.java` - інтерфейс сховища (контракт для пошуку/оновлення).
- `src/main/java/ua/chnu/response/service/ItemResponseService.java` - сервіс, що повертає `API response`.
- `src/test/java/ua/chnu/response/service/ItemResponseServiceTest.java` - тестовий набір із 7 сценаріїв.

## Запуск тестів

```bash
mvn test
```

Очікуваний результат:
- `Tests run: 7, Failures: 0, Errors: 0, Skipped: 0`
- `BUILD SUCCESS`

## Скрін Тесту

![Test screenshot](./responce.png)
