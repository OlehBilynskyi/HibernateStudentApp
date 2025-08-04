package org.example.app.entity;

import jakarta.persistence.*;  // Імпортуємо анотації JPA
import java.util.HashSet; // Реалізація множини
import java.util.Objects; // Для equals і hashCode
import java.util.Set; // Інтерфейс для колекції

@Entity // Позначає, що клас є сутністю
@Table(name = "student") // Відповідає таблиці student у БД

public class Student {

    @Id // Первинний ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоматичне збільшення ID
    private Long id;

    @Column(name = "first_name", nullable = false) // Колонка first_name, не може бути null
    private String firstName;

    @Column(name = "last_name", nullable = false) // Колонка last_name, не може бути null
    private String lastName;

    @Column(name = "email", unique = true, nullable = false) // Email має бути унікальним і не порожнім
    private String email;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    /* Один студент має багато домашок
    mappedBy — вказує, що зв’язок з іншого боку (в Homework — поле student)
    / cascade — при збереженні студента збережуться й домашки
    orphanRemoval — якщо видалити домашку з Set — вона також буде видалена з БД
     */
    private Set<Homework> homeworks = new HashSet<>();

    public Student(){
    }
    // Гетери та сетери
    public Long getId() { return id; }
    public void setId (Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() {return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Set<Homework> getHomeworks() { return homeworks; }
    public void  setHomeworks (Set<Homework> homeworks) { this.homeworks = homeworks; }

    // Додає домашнє завдання до студента
    public void addHomework(final Homework homework) {
        homeworks.add(homework);
        homework.setStudent(this); // Встановлюємо зв'язок у зворотному напрямку
    }
    // Видаляє домашнє завдання у студента
    public void removeHomework(final Homework homework) {
        homeworks.remove(homework);
        homework.setStudent(null); // Прибираємо посилання на студента
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return  true; // Якщо об’єкти однакові
        if (!(o instanceof Student)) return false; // Якщо не Student — false
        Student student = (Student) o; // Приводимо до Student
        return Objects.equals(id, student.id); // Порівнюємо лише id
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // Хешуємо лише id
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';

    }
}
