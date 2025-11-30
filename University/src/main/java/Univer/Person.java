package Univer;

import java.util.InputMismatchException;

/**
 * Класс, описывающий персону
 */
public abstract class Person {
    public enum Gender {MALE, FEMALE;}

    private String name;    //< имя
    private String surname; //< фамилия
    private Gender gender;  //< пол
    private String faculty; //< факультет

    /**
     * Конструктор
     *
     * @param name    имя
     * @param surname фамилия
     * @param gender  пол
     * @param faculty факултьет
     * @throws IllegalArgumentException ошибка валидации
     */
    public Person(String name, String surname, Gender gender, String faculty) throws IllegalArgumentException {
        try {
            setName(name);
            setSurname(surname);
            setGender(gender);
            setFaculty(faculty);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    /**
     * Получить имя
     *
     * @return имя
     */
    public String getName() {
        return name;
    }

    /**
     * Получить фамилию
     *
     * @return фамилия
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Получить пол
     *
     * @return пол
     */
    public Gender getGender() {
        return gender;
    }

    /**
     * Получить факультет
     *
     * @return факультет
     */
    public String getFaculty() {
        return faculty;
    }

    /**
     * Установить имя
     *
     * @param name имя
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (name.matches(".*\\d.*")) {
            throw new InputMismatchException("В имени не должно быть цифр");
        }
        this.name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        ;
    }

    /**
     * Установить фамилию
     *
     * @param surname фамилия
     */
    public void setSurname(String surname) {
        if (surname == null || surname.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (surname.matches(".*\\d.*")) {
            throw new InputMismatchException("В имени не должно быть цифр");
        }
        this.surname = surname.substring(0, 1).toUpperCase() + surname.substring(1).toLowerCase();
    }

    /**
     * Установить пол
     *
     * @param gender пол
     */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /**
     * Установить факультет
     *
     * @param faculty факультет
     */
    public void setFaculty(String faculty) {
        this.faculty = faculty.substring(0, 1).toUpperCase() + faculty.substring(1).toLowerCase();
    }

    /**
     * Вывод на печать
     */
    public void print() {
        System.out.println("This is " + getName() + " " + getSurname() + ". " +
                ((getGender() == Gender.MALE) ? "He" : "She") +
                (this instanceof Teacher ? " teaches " : " studies ") + "at " + getFaculty());
    }
}
