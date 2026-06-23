package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class GestorColecciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Inicialización de las colecciones basadas en la presentación
        List<String> miArrayList = new ArrayList<>();
        Set<String> miHashSet = new HashSet<>();
        Map<String, String> miHashMap = new HashMap<>();

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ DE COLECCIONES ===");
            System.out.println("1. Gestionar List (ArrayList)");
            System.out.println("2. Gestionar Set (HashSet)");
            System.out.println("3. Gestionar Map (HashMap)");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    menuArrayList(scanner, miArrayList);
                    break;
                case "2":
                    menuHashSet(scanner, miHashSet);
                    break;
                case "3":
                    menuHashMap(scanner, miHashMap);
                    break;
                case "4":
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
        scanner.close();
    }

    // --- 1. GESTIÓN DE ARRAYLIST ---
    private static void menuArrayList(Scanner scanner, List<String> lista) {
        System.out.println("\n--- Menú ArrayList ---");
        System.out.println("1. Insertar elemento");
        System.out.println("2. Editar elemento (por índice)");
        System.out.println("3. Eliminar elemento (por índice)");
        System.out.println("4. Mostrar elementos");
        System.out.print("Opción: ");
        String opc = scanner.nextLine();

        switch (opc) {
            case "1":
                System.out.print("Ingresa el valor a insertar: ");
                lista.add(scanner.nextLine());
                System.out.println("Elemento agregado.");
                break;
            case "2":
                System.out.print("Ingresa el índice a editar (0 a " + (lista.size() - 1) + "): ");
                try {
                    int index = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingresa el nuevo valor: ");
                    lista.set(index, scanner.nextLine());
                    System.out.println("Elemento actualizado.");
                } catch (Exception e) {
                    System.out.println("Índice no válido.");
                }
                break;
            case "3":
                System.out.print("Ingresa el índice a eliminar: ");
                try {
                    int indexEliminar = Integer.parseInt(scanner.nextLine());
                    lista.remove(indexEliminar);
                    System.out.println("Elemento eliminado.");
                } catch (Exception e) {
                    System.out.println("Índice no válido.");
                }
                break;
            case "4":
                System.out.println("Contenido del ArrayList: " + lista);
                break;
            default:
                System.out.println("Opción incorrecta.");
        }
    }

    // --- 2. GESTIÓN DE HASHSET ---
    private static void menuHashSet(Scanner scanner, Set<String> set) {
        System.out.println("\n--- Menú HashSet ---");
        System.out.println("1. Insertar elemento");
        System.out.println("2. Editar elemento (Eliminar y crear nuevo)");
        System.out.println("3. Eliminar elemento");
        System.out.println("4. Mostrar elementos");
        System.out.print("Opción: ");
        String opc = scanner.nextLine();

        switch (opc) {
            case "1":
                System.out.print("Ingresa el valor a insertar: ");
                boolean agregado = set.add(scanner.nextLine());
                if(agregado) {
                    System.out.println("Elemento agregado.");
                } else {
                    System.out.println("El elemento ya existe (HashSet no permite duplicados).");
                }
                break;
            case "2":
                System.out.print("Ingresa el valor exacto que deseas cambiar: ");
                String viejo = scanner.nextLine();
                if (set.contains(viejo)) {
                    set.remove(viejo);
                    System.out.print("Ingresa el nuevo valor: ");
                    set.add(scanner.nextLine());
                    System.out.println("Elemento actualizado.");
                } else {
                    System.out.println("El elemento no se encuentra en el Set.");
                }
                break;
            case "3":
                System.out.print("Ingresa el valor a eliminar: ");
                if (set.remove(scanner.nextLine())) {
                    System.out.println("Elemento eliminado.");
                } else {
                    System.out.println("Elemento no encontrado.");
                }
                break;
            case "4":
                System.out.println("Contenido del HashSet: " + set);
                break;
            default:
                System.out.println("Opción incorrecta.");
        }
    }

    // --- 3. GESTIÓN DE HASHMAP ---
    private static void menuHashMap(Scanner scanner, Map<String, String> mapa) {
        System.out.println("\n--- Menú HashMap ---");
        System.out.println("1. Insertar par Clave-Valor");
        System.out.println("2. Editar valor (por clave)");
        System.out.println("3. Eliminar par (por clave)");
        System.out.println("4. Mostrar diccionario");
        System.out.print("Opción: ");
        String opc = scanner.nextLine();

        switch (opc) {
            case "1":
                System.out.print("Ingresa la Clave (única): ");
                String clave = scanner.nextLine();
                System.out.print("Ingresa el Valor: ");
                String valor = scanner.nextLine();
                mapa.put(clave, valor);
                System.out.println("Par agregado/actualizado.");
                break;
            case "2":
                System.out.print("Ingresa la Clave a editar: ");
                String claveEdit = scanner.nextLine();
                if (mapa.containsKey(claveEdit)) {
                    System.out.print("Ingresa el nuevo valor: ");
                    mapa.put(claveEdit, scanner.nextLine());
                    System.out.println("Valor actualizado exitosamente.");
                } else {
                    System.out.println("La clave no existe en el Map.");
                }
                break;
            case "3":
                System.out.print("Ingresa la Clave a eliminar: ");
                String claveDel = scanner.nextLine();
                if (mapa.remove(claveDel) != null) {
                    System.out.println("Par clave-valor eliminado.");
                } else {
                    System.out.println("La clave no existe.");
                }
                break;
            case "4":
                System.out.println("Contenido del HashMap: " + mapa);
                break;
            default:
                System.out.println("Opción incorrecta.");
        }
    }
}
