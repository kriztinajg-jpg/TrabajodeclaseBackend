package application;

import entities.student; // Asegúrate que la S de Student sea Mayúscula
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Cristina", "Mateo", "Valentina", "Lucas", "Elena"};
        int[] birthYears = {1995, 2000, 1998, 2005, 1992};

        // 4️⃣ Lista de edades vacía
        List<Integer> agesList = new ArrayList<>();

        // 5️⃣ EJECUCIÓN (Llamada a los métodos)
        // Primero: Mostramos el saludo que está en la clase Student
        showMessage(student.GREETING_MESSAGE);

        // Segundo: Llenamos la lista de edades usando los años del arreglo
        fillAgesList(agesList, birthYears);

        // Tercero: Mostramos la lista final de nombres con sus edades
        listStudents(names, agesList);
    }

    // --- AQUÍ EMPIEZAN LOS MÉTODOS (Las acciones) ---

    // 🔹 Método 1: Mostrar mensajes (showMessage)
    public static void showMessage(String message) {
        System.out.println(message);
    }

    // 🔹 Método 2: Calcular y llenar la lista (fillAgesList)
    public static void fillAgesList(List<Integer> ages, int[] years) {
        student helper = new student(); // Usamos el "molde" Student para calcular
        for (int year : years) {
            int calculatedAge = helper.calculateAge(year);
            ages.add(calculatedAge); // Guardamos la edad en la lista
        }
    }

    // 🔹 Método 3: Listar estudiantes y edades (listStudents)
    public static void listStudents(String[] names, List<Integer> ages) {
        System.out.println("\n--- LIST OF STUDENTS ---");
        for (int i = 0; i < names.length; i++) {
            System.out.println("Student: " + names[i] + " | Age: " + ages.get(i));
        }
    }
}