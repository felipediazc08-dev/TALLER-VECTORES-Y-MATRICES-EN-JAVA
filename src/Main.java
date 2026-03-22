import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado=new Scanner (System.in);
        System.out.println("======================================");
        System.out.println("      REGISTRO DE NOTAS ESTUDIANTES   ");
        System.out.println("======================================");
        System.out.println();
        System.out.println("Ingrese la cantidad de estudiantes: ");
        int estudiantes= teclado.nextInt();
        double[] notas = new double[estudiantes];
        double nota;
        for (int i=0;i<estudiantes;i++){
            do {
                System.out.println("Ingrese una nota: " + (i + 1) + " :" + "de 0 a 5: ");
                nota = teclado.nextDouble();
                if (nota < 0 || nota > 5) {
                    System.out.println("Error la nota tiene que esatar entre 0 y 5");


                }

            }while (nota < 0 || nota > 5) ;
            notas[i] = nota;
        }
        double suma = 0;
        double notaMayor = notas[0];
        double notaMenor = notas[0];
        int aprobados = 0;
        int reprobados = 0;
        System.out.println();
        System.out.println("======================================");
        System.out.println("         LISTA DE NOTAS               ");
        System.out.println("======================================");
        System.out.println();
        for (int i= 0; i < estudiantes; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + notas[i]);
            suma += notas[i];

            if (notas[i] > notaMayor) {
                notaMayor = notas[i];
            }
            if (notas[i] < notaMenor) {
                notaMenor = notas[i];
            }
            if (notas[i] >= 3.0) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        double promedio = suma / estudiantes;
        System.out.println();
        System.out.println("======================================");
        System.out.println("          ESTADÍSTICAS                 ");
        System.out.println("======================================");
        System.out.println();
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota mayor: " + notaMayor);
        System.out.println("Nota menor: " + notaMenor);
        System.out.println("Estudiantes aprobados: " + aprobados);
        System.out.println("Estudiantes reprobados: " + reprobados);
    }
}