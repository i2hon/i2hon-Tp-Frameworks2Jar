package org.example.Honcharuk.framework;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;


public class Framework {
    private static final String PROPERTY_NAME = "acciones";
    private List<Accion> acciones;

    public Framework(String pathConfig) {
        acciones = new ArrayList<>();

        try {
            Properties prop = new Properties();
            FileInputStream archivo = new FileInputStream(pathConfig);
            prop.load(archivo);

            String clases = prop.getProperty(PROPERTY_NAME);
            String[] nombresClases = clases.split(";");

            for (String nombreClase : nombresClases) {

                Class<?> c = Class.forName(nombreClase.trim());
                Accion accion = (Accion)c.getDeclaredConstructor().newInstance();

                acciones.add(accion);
            }
        } catch (Exception e) {
            throw new RuntimeException("No pude cargar las acciones", e);
        }
    }

    public void ejecutar() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        boolean salir = false;
        while (!salir) {
            System.out.println("Bienvenido, estas son sus opciones:");

            for (int i = 0; i < acciones.size(); i++) {
                Accion accion = acciones.get(i);

                System.out.println((i + 1) + ": " + accion.nombreItemMenu() + " ("
                                + accion.descripcionItemMenu() + ")"
                );
            }
            // si cargastes 2 acciones la salida seria la opcion 3 si cargas N cantidad de acciones
            // seria N+1 la opcion de la salida
            System.out.println((acciones.size() + 1) + ". Salir");

            System.out.print("\nIngrese su opción: ");

            int opcion = Integer.parseInt(scanner.nextLine());

            if (opcion == acciones.size() + 1) {
                salir = true;
                System.out.println("Programa finalizado.");
            } else{
                //comprueba que la opcion elejida este en el rago permitido
                if (opcion >= 1 && opcion <= acciones.size()) {

                    try {
                        acciones.get(opcion - 1).ejecutar();
                    } catch (Exception e) {
                        System.out.println("Error ejecutando acción.");
                    }
                }
            }
        }
    }
}
