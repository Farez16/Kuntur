/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Sesion_Usuario {

    // Variable estática para guardar el Estudiante
    private static Estudiante estudianteActual;
    private static Admin adminActual;
    private static Tutor tutorActual;

    // Método para establecer el tutor
    public static void setTutorActual(Tutor tutor) {
        tutorActual = tutor;
    }

    // Método para obtener el tutor
    public static Tutor getTutorActual() {
        return tutorActual;
    }

    // Método para establecer el Estudiante actual
    public static void setEstudianteActual(Estudiante estudiante) {
        estudianteActual = estudiante;
    }

    // Método para establecer el Admin actual
    public static void setAdminActual(Admin admin) {
        adminActual = admin;
    }
    // Método para obtener el Admin actual

    public static Admin getAdminActual() {
        return adminActual;
    }

    // Método para obtener el Estudiante actual
    public static Estudiante getEstudianteActual() {
        return estudianteActual;
    }
}

