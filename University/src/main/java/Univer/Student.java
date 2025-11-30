package Univer;

/**
 * Класс студент
 */
public abstract class Student extends Person {

    /**
     * Конструктор
     *
     * @param name    имя
     * @param surname фамилия
     * @param gender  пол
     * @param faculty факультет
     * @throws IllegalArgumentException ошибка валидации
     */
    public Student(String name, String surname, Gender gender, String faculty) throws IllegalArgumentException {
        super(name, surname, gender, faculty);
    }
}
