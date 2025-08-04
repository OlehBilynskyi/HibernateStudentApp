package org.example.app.dao;

import jakarta.persistence.*; // Імпорт основних класів JPA
import org.example.app.entity.Student; // Імпорт сутності Student

import java.util.List; // Для повернення списку студентів
import java.util.logging.Level;
import java.util.logging.Logger; // Для логування

public class StudentDao implements GenericDao<Student, Long> { // Клас реалізує інтерфейс GenericDao

    private final EntityManagerFactory emf; // Фабрика EntityManager'ів
    private static final Logger LOGGER = Logger.getLogger(StudentDao.class.getName()); // Створення логера

    public StudentDao() {
        emf = Persistence.createEntityManagerFactory("myPersistenceUnit"); // Ініціалізація фабрики
    }

    @Override
    public void save(Student student) {
        // try-with-resources автоматично закриє EntityManager
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction(); // Починаємо транзакцію
            tx.begin();
            em.persist(student); // Зберігаємо об’єкт у базі
            tx.commit(); // Фіксуємо зміни
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error saving student", e); // Лог помилки
        }
    }

    @Override
    public Student findByEmail(String email) {
        try (EntityManager em = emf.createEntityManager()) {
            // Пошук студента за email
            TypedQuery<Student> query = em.createQuery(
                    "SELECT s FROM Student s WHERE s.email = :email", Student.class);
            query.setParameter("email", email);
            return query.getSingleResult(); // Повернення знайденого студента
        } catch (NoResultException e) {
            return null; // Якщо студент не знайдений — повертаємо null
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error finding student by email", e); // Інші помилки
            return null;
        }
    }

    @Override
    public Student findById(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(Student.class, id); // Знаходимо студента по ID
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error finding student by ID", e); // Лог помилки
            return null;
        }
    }

    @Override
    public List<Student> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            // Повертаємо список усіх студентів
            TypedQuery<Student> query = em.createQuery("SELECT s FROM Student s", Student.class);
            return query.getResultList();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error retrieving students", e); // Лог помилки
            return List.of(); // Повертаємо порожній список у разі помилки
        }
    }

    @Override
    public Student update(Student student) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            Student updated = em.merge(student); // Оновлення існуючого студента
            tx.commit();
            return updated;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error updating student", e); // Лог помилки
            return null;
        }
    }

    @Override
    public boolean deleteById(Long id) {
        try (EntityManager em = emf.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            Student student = em.find(Student.class, id); // Пошук студента по ID
            if (student == null) return false;
            tx.begin();
            em.remove(student); // Видалення студента
            tx.commit();
            return true;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error deleting student", e); // Лог помилки
            return false;
        }
    }
}
