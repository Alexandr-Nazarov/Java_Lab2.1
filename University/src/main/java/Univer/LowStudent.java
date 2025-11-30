package Univer;

/**
 * Класс, описывающий бакалавров и магистров
 */
public class LowStudent extends Student {

    public enum Level {BACHELOR, MASTER}

    private Level level;   //< ступень
    private int curse;      //< курс


    /**
     * Конструктор
     *
     * @param level ступень
     * @param curse курс
     * @throws IllegalArgumentException ошибка валидации
     */
    public LowStudent(String name, String surname, Gender gender, String faculty, Level level, int curse)
            throws IllegalArgumentException {
        super(name, surname, gender, faculty);
        try {
            setLevel(level);
            setCurse(curse);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    /**
     * Получить ступень
     *
     * @return ступень
     */
    public Level getLevel() {
        return level;
    }

    /**
     * получить курс
     *
     * @return номер курса
     */
    public int getCurse() {
        return curse;
    }

    /**
     * Установить ступень
     *
     * @param level ступень
     */
    public void setLevel(Level level) {
        this.level = level;
    }

    /**
     * Установить курс
     *
     * @param curse курс
     */
    public void setCurse(int curse) {
        if (curse < 1 || curse > 4) {
            throw new IllegalArgumentException("Неверно указан курс");
        }
        this.curse = curse;
    }

    /**
     * Вывод на печать
     */
    public void print() {
        //   ((Person)this).print();
        super.print();
        System.out.println(((super.getGender() == Gender.MALE) ? "He" : "She") + " is " + getCurse() + "'th year " +
                getLevel() + " student" + "\n=====================");
    }
}
