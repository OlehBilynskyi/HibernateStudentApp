package org.example.app.entity;

import jakarta.persistence.*; // Імпортуємо всі потрібні анотації JPA
import java.time.LocalDate; // Клас для дати дедлайну
import java.util.Objects; // Для equals() та hashCode()

@Entity // Позначає, що цей клас є сутністю (entity) для JPA
@Table(name = "homework") // Назва таблиці в базі даних

public class Homework {

    @Id // Позначає, що це первинний ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоматичне збільшення ID
    private Long id;

    @Column(nullable = false, length = 1000)  // Поле обов’язкове, з максимальною довжиною 1000 символів
    private String description;

    @Column // Звичайна колонка (може бути null)
    private LocalDate deadline;

    @Column
    private int mark;

    @ManyToOne(fetch = FetchType.LAZY) // Багато дз може бути у одного студента
    @JoinColumn(name = "student_id") // Назва колонки в таблиці homework, що є зовнішнім ключем
    private Student student;

    public Homework(){
        // Порожній конструктор обов’язковий для JPA
    }
    // Гетери та сетери — для доступу до полів
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public int getMark() { return mark; }
    public void setMark(int mark) { this.mark = mark; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    // Перевизначення equals — для правильного порівняння об’єктів
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Якщо посилання однакові
        if (!(o instanceof Homework homework)) return false; // Якщо не Homework — false
        return Objects.equals(id, homework.id); // Якщо id однакові — об’єкти вважаються рівними
    }

    // Перевизначення hashCode — потрібно для колекцій Set
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // toString — для зручного виводу інформації про об’єкт
    @Override
    public String toString() {
        return "Homework{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", deadline=" + deadline +
                ", mark=" + mark +
                '}';
    }
}
