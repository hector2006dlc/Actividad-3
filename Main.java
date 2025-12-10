import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        int cantidad = 0;
        boolean cantidadValida = false;


        while (!cantidadValida) {
            String entrada = JOptionPane.showInputDialog(
                    null,
                    "Ingrese la cantidad de puntajes a registrar (entre 5 y 15):",
                    "EduTech Games - Registro",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (entrada == null) {

                int confirmar = JOptionPane.showConfirmDialog(
                        null,
                        "¿Desea salir del programa?",
                        "Confirmar salida",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmar == JOptionPane.YES_OPTION) {
                    System.exit(0);
                } else {
                    continue;
                }
            }

            try {
                cantidad = Integer.parseInt(entrada.trim());
                if (cantidad >= 5 && cantidad <= 15) {
                    cantidadValida = true;
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Valor inválido. Debe estar entre 5 y 15.",
                            "Error de rango",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Entrada no válida. Ingrese un número entero.",
                        "Error de formato",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        int[] puntajes = new int[cantidad];


        for (int i = 0; i < cantidad; i++) {
            boolean puntajeValido = false;
            while (!puntajeValido) {
                String entrada = JOptionPane.showInputDialog(
                        null,
                        "Ingrese el puntaje #" + (i + 1) + " (0 a 100):",
                        "EduTech Games - Puntajes",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (entrada == null) {
                    int confirmar = JOptionPane.showConfirmDialog(
                            null,
                            "¿Desea salir del programa?",
                            "Confirmar salida",
                            JOptionPane.YES_NO_OPTION
                    );
                    if (confirmar == JOptionPane.YES_OPTION) {
                        System.exit(0);
                    } else {
                        continue;
                    }
                }

                try {
                    int p = Integer.parseInt(entrada.trim());
                    if (p >= 0 && p <= 100) {
                        puntajes[i] = p;
                        puntajeValido = true;
                    } else {
                        JOptionPane.showMessageDialog(
                                null,
                                "Puntaje fuera de rango. Debe estar entre 0 y 100.",
                                "Error de rango",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Entrada no válida. Ingrese un número entero.",
                            "Error de formato",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }


        int mayor = puntajes[0];
        int menor = puntajes[0];
        int suma = 0;
        int contador90 = 0;

        for (int i = 0; i < cantidad; i++) {
            int p = puntajes[i];
            if (p > mayor) mayor = p;
            if (p < menor) menor = p;
            suma += p;
            if (p >= 90) contador90++;
        }

        double promedio = (double) suma / cantidad;


        String resumen = "Resultados estadísticos:\n"
                + "• Puntaje más alto: " + mayor + "\n"
                + "• Puntaje más bajo: " + menor + "\n"
                + "• Promedio general: " + String.format("%.2f", promedio) + "\n"
                + "• Cantidad de puntajes ≥ 90: " + contador90;
        JOptionPane.showMessageDialog(
                null,
                resumen,
                "EduTech Games - Estadísticas",
                JOptionPane.INFORMATION_MESSAGE
        );


        boolean continuarMenu = true;
        while (continuarMenu) {
            String opcionStr = JOptionPane.showInputDialog(
                    null,
                    "Menú\n"
                            + "1. Ver todos los puntajes\n"
                            + "2. Ver puntajes aprobados (≥ 60)\n"
                            + "3. Ver puntajes reprobados (< 60)\n"
                            + "4. Salir\n\n"
                            + "Ingrese una opción (1-4):",
                    "EduTech Games - Menú",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (opcionStr == null) {
                break;
            }
            int opcion;
            try {
                opcion = Integer.parseInt(opcionStr.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Opción inválida. Ingrese un número entre 1 y 4.",
                        "Error de opción",
                        JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            if (opcion == 1) {
                String lista = "Todos los puntajes:\n";
                for (int i = 0; i < cantidad; i++) {
                    lista += "#" + (i + 1) + ": " + puntajes[i] + "\n";
                }
                JOptionPane.showMessageDialog(
                        null,
                        lista,
                        "Listado completo",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else if (opcion == 2) {
                String lista = "Puntajes aprobados (≥ 60):\n";
                boolean hay = false;
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] >= 60) {
                        lista += "#" + (i + 1) + ": " + puntajes[i] + "\n";
                        hay = true;
                    }
                }
                if (!hay) lista += "No hay puntajes aprobados.";
                JOptionPane.showMessageDialog(
                        null,
                        lista,
                        "Aprobados",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else if (opcion == 3) {
                String lista = "Puntajes reprobados (< 60):\n";
                boolean hay = false;
                for (int i = 0; i < cantidad; i++) {
                    if (puntajes[i] < 60) {
                        lista += "#" + (i + 1) + ": " + puntajes[i] + "\n";
                        hay = true;
                    }
                }
                if (!hay) lista += "No hay puntajes reprobados.";
                JOptionPane.showMessageDialog(
                        null,
                        lista,
                        "Reprobados",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else if (opcion == 4) {
                continuarMenu = false;
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Opción fuera de rango. Elija entre 1 y 4.",
                        "Error de opción",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Gracias por usar EduTech Games. ¡Hasta pronto!",
                "Salir",
                JOptionPane.INFORMATION_MESSAGE
        );

        System.exit(0);
    }
}