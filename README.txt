1. Cтворюємо Maven-проект у IntelliJ IDEA
2. Додаємо залежності у pom.xml
3. Створюємо структуру всіх папок
4. Створюємо файл persistence.xml та налаштовуємо його
5. У папці entity створюємо класи Student та Homework
6. У папці dao створюємо інтерфейс GenericDao та клас StudentDao
7. Реалізовуємо клас Main у папці app
8. Збираємо проект Build -> Rebuild Project та запускаємо Main
9. Вводимо всі дані у консолі 
10. Перевіряємо у MySQL Workbench чи наповнились таблиці:
    USE my_database;
    SELECT * FROM student;
    SELECT * FROM homework;
