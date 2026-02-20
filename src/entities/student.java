package entities;

public class student {
    public String name;
    public int birthYear;
    public static final String GREETING_MESSAGE = "Bienvenido Estudiante";
    public static final int CURRENT_YEAR = 2026;

    public int calculateAge(int year) {
        return CURRENT_YEAR - year;
    }
}
