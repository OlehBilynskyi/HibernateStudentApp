package org.example.app.dao;

import java.util.List; // Імпортуємо клас List для повернення списків
// Загальний (generic) інтерфейс DAO для роботи з будь-якими сутностями
public interface GenericDao<T, ID> {
    // Метод для збереження нової сутності
    void save(T entity);
    // Метод для пошуку сутності за її ID
    T findById(ID id);
    // Метод для пошуку сутності за email
    T findByEmail(String email);
    // Метод для отримання списку всіх сутностей
    List<T> findAll();
    // Метод для оновлення наявної сутності
    T update(T entity);
    // Метод для видалення сутності за її ID
    boolean deleteById(ID id);
}
