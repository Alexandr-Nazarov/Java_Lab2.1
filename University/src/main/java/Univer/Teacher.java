package Univer;

/**
 * Класс, описывающий преподавателя
 */
public class Teacher extends Person {

    public enum Degree {CANDIDATE, MSC, PHD}

    private Degree degree;  //< ученая степень
    private String spec;    //< специализация

    public Teacher(String name, String surname, Gender gender, String faculty, Degree degree, String spec)
            throws IllegalArgumentException {
        super(name, surname, gender, faculty);
        setDegree(degree);
        setSpec(spec);
    }

    /**
     * Получить степень
     *
     * @return степень
     */
    public Degree getDegree() {
        return degree;
    }

    /**
     * Получить спецализацию
     *
     * @return спецализация
     */
    public String getSpec() {
        return spec;
    }

    /**
     * Установить степень
     *
     * @param degree степень
     */
    public void setDegree(Degree degree) {
        this.degree = degree;
    }

    /**
     * Установить специализацию
     *
     * @param spec специализация
     */
    public void setSpec(String spec) {
        this.spec = spec;
    }

    /**
     * Вывод на печать
     */
    public void print() {
        super.print();
        System.out.println(((super.getGender() == Gender.MALE) ? "He" : "She") + " has " + getDegree() +
                " degree in " + getSpec() + "\n=====================");
    }
}
