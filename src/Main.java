import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("===================================================");
        System.out.println("      REGISTRO DE NOTAS DEL ESTUDIANTE Y MATEIAS   ");
        System.out.println("===================================================");
        System.out.println();

        System.out.println("Ingrese la cantidad de estudiantes: ");
        int estudiantes = teclado.nextInt();
        System.out.println();
        System.out.println("Ingrese el numero de materias: ");
        int materias = teclado.nextInt();

        double[][] notas = new double[estudiantes][materias];

        for (int i = 0; i < estudiantes; i++) {
            for (int j = 0; j < materias; j++) {
                double nota;
                do {
                    System.out.print("Ingrese la nota del estudiante " + (i + 1) + ", en la materia " + (j + 1) + " de 0 a 5: ");
                    nota = teclado.nextDouble();
                    if (nota < 0 || nota > 5) {
                        System.out.println("Error: la nota debe estar entre 0 y 5.");
                    }
                } while (nota < 0 || nota > 5);
                notas[i][j] = nota;


            }
        }
        System.out.println();
        System.out.println("======================================");
        System.out.println("            TABLA DE NOTAS            ");
        System.out.println("======================================");
        System.out.println();
        for (int j = 0; j < materias; j++) {
            System.out.print("M" + (j + 1) + "   ");
        }
        System.out.println();
        for (int i = 0; i < estudiantes; i++) {
            System.out.print("E" + (i + 1) + "          ");
            for (int j = 0; j < materias; j++) {
                System.out.print(notas[i][j] + "   ");
            }
            System.out.println();
        }
        System.out.println("--- Promedio por estudiante ---");
        double sumaTotal = 0;
        for (int i = 0; i < estudiantes; i++) {
            double suma = 0;
            for (int j = 0; j < materias; j++) {
                suma += notas[i][j];
            }
            double promedio = suma / materias;
            sumaTotal += suma;
            System.out.println("Estudiante " + (i + 1) + ": " + promedio);
        }
        System.out.println();
        System.out.println("--- Promedio por materia ---");
        for (int j = 0; j < materias; j++) {
            double suma = 0;
            for (int i = 0; i < estudiantes; i++) {
                suma += notas[i][j];
            }
            double promedio = suma / estudiantes;
            System.out.println("Materia " + (j + 1) + ": " + promedio);
        }
        double promedioGeneral = sumaTotal / (estudiantes * materias);
        System.out.printf("Promedio general: "+ promedioGeneral);


    }
}