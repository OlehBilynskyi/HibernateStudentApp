package org.example.app;

import org.example.app.dao.StudentDao;
import org.example.app.entity.Homework;
import org.example.app.entity.Student;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

// Створюємо сканер для зчитування введення користувача з консолі
        try (Scanner scanner = new Scanner(System.in)) {

            // Створюємо DAO-об'єкт для збереження студента в базу даних
            StudentDao studentDao = new StudentDao();

            // Зчитування імені студента
            System.out.println("Введіть ім'я студента:");
            String firstName = scanner.nextLine();

            // Зчитування прізвища студента
            System.out.println("Введіть прізвище студента:");
            String lastName = scanner.nextLine();

            // Зчитування email студента
            System.out.println("Введіть email студента:");
            String email = scanner.nextLine();

            // Створюємо об'єкт студента та заповнюємо його поля
            Student student = new Student();
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);

            // Зчитування опису домашнього завдання
            System.out.println("Введіть опис домашнього завдання:");
            String description = scanner.nextLine();

            // Ініціалізація змінної для дедлайну
            LocalDate deadline = null;
            while (deadline == null) {
                System.out.println("Введіть крайній термін (у форматі YYYY-MM-DD):");
                String deadlineStr = scanner.nextLine();
                try {
                    // Парсимо рядок у дату
                    deadline = LocalDate.parse(deadlineStr);
                } catch (DateTimeParseException e) {
                    // Якщо формат дати неправильний - повідомляємо користувача
                    System.out.println("Некоректний формат дати. Спробуйте ще раз.");
                }
            }

            // Ініціалізація змінної для оцінки
            int mark = 0;
            while (true) {
                System.out.println("Введіть оцінку за домашнє завдання (число):");
                String markStr = scanner.nextLine();
                try {
                    // Парсимо рядок у число
                    mark = Integer.parseInt(markStr);
                    break;
                } catch (NumberFormatException e) {
                    // Якщо користувач ввів не число - виводимо повідомлення
                    System.out.println("Це не число. Спробуйте ще раз.");
                }
            }

            // Створюємо об'єкт домашнього завдання
            Homework homework = new Homework();
            homework.setDescription(description);
            homework.setDeadline(deadline);
            homework.setMark(mark);

            // Додаємо домашнє завдання до студента
            student.addHomework(homework);

            // Зберігаємо студента (разом із завданням) у базу даних
            studentDao.save(student);

            // Повідомлення про успішне збереження
            System.out.println("Студента з домашнім завданням збережено!");

        }
    }
}
