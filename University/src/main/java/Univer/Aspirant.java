package Univer;

/**
 * Класс, описывающий аспирантов
 */
public class Aspirant extends Student {

    private String theme;   //< тема диссертации

    /**
     * Конструктор
     *
     * @param name    имя
     * @param surname фамилия
     * @param gender  пол
     * @param faculty факультет
     * @param theme   тема
     * @throws IllegalArgumentException ошибка валидации
     */
    public Aspirant(String name, String surname, Gender gender, String faculty, String theme) throws IllegalArgumentException {
        super(name, surname, gender, faculty);
        try {
            setTheme(theme);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    /**
     * Получить тему
     *
     * @return тема
     */
    public String getTheme() {
        return theme;
    }

    /**
     * Установить тему
     *
     * @param theme темf
     */
    public void setTheme(String theme) {
        if (theme == null || theme.trim().isEmpty()) {
            throw new IllegalArgumentException("Тема диссертации не может быть пустой");
        }
        this.theme = theme;
    }

    /**
     * Вывод на печать
     */
    public void print() {
        super.print();
        System.out.println(((super.getGender() == Gender.MALE) ? "Hes" : "Her") + " thesis title is " +
                getTheme() + "\n=====================");
    }
}
