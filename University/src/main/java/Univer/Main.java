package Univer;

public class Main {

    /**
     * Вывод на печать
     *
     * @param persons персоны
     */
    private static void printAll(Person[] persons) {
        for (Person person : persons) {
            if (person != null) {
                person.print();
            }
        }
    }

    public static void main(String[] args) {
        try {
            Person[] persons = new Person[6];
            persons[0] = new Teacher("Ronald", "Turner", Person.Gender.MALE,
                    "Computer science", Teacher.Degree.PHD, "Programming paradigms");
            persons[1] = new Teacher("Ruth", "Hollings", Person.Gender.FEMALE,
                    "Jurisprudence", Teacher.Degree.MSC, "Domestic arbitration");
            persons[2] = new LowStudent("Leo", "Wilkinson", Person.Gender.MALE,
                    "Computer science", LowStudent.Level.BACHELOR, 3);
            persons[3] = new LowStudent("Anna", "Cunningham", Person.Gender.FEMALE,
                    "World economy", LowStudent.Level.BACHELOR, 1);
            persons[4] = new LowStudent("Jill", "Lundqvist", Person.Gender.FEMALE,
                    "Jurisprudence", LowStudent.Level.MASTER, 1);
            persons[5] = new Aspirant("Ronald", "Correa", Person.Gender.MALE,
                    "Computer science", "Design of a functional programming language.");

            printAll(persons);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

