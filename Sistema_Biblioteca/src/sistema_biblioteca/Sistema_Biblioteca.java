/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_biblioteca;

/**
 *
 * @author hugosalvadorduronmolina
 */
import java.util.Scanner;
import java.util.InputMismatchException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

public class Sistema_Biblioteca {
    
    // Constantes para los arrays
    private static final int MAX_LIBROS = 100;
    private static final int MAX_USUARIOS = 50;
    private static final int MAX_PRESTAMOS = 200;
    
    // Arrays para almacenar datos
    private static String[] titulosLibros = new String[MAX_LIBROS];
    private static String[] autoresLibros = new String[MAX_LIBROS];
    private static String[] isbnsLibros = new String[MAX_LIBROS];
    private static int[] cantidadesLibros = new int[MAX_LIBROS];
    private static boolean[] estadosLibros = new boolean[MAX_LIBROS]; // true = disponible
    
    private static String[] nombresUsuarios = new String[MAX_USUARIOS];
    private static String[] idsUsuarios = new String[MAX_USUARIOS];
    private static String[] emailsUsuarios = new String[MAX_USUARIOS];
    private static int[] prestamosActivosUsuarios = new int[MAX_USUARIOS];
    
    private static String[] idsPrestamos = new String[MAX_PRESTAMOS];
    private static String[] isbnsPrestamos = new String[MAX_PRESTAMOS];
    private static String[] idsUsuariosPrestamos = new String[MAX_PRESTAMOS];
    private static Date[] fechasPrestamo = new Date[MAX_PRESTAMOS];
    private static Date[] fechasDevolucion = new Date[MAX_PRESTAMOS];
    private static boolean[] estadosPrestamos = new boolean[MAX_PRESTAMOS]; // true = activo
    
    // Contadores
    private static int contadorLibros = 0;
    private static int contadorUsuarios = 0;
    private static int contadorPrestamos = 0;
    
    private static Scanner scanner = new Scanner(System.in);
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    
    public static void main(String[] args) {
        inicializarDatosPrueba();
        mostrarMenuPrincipal();
    }
    
    private static void inicializarDatosPrueba() {
        // Libros de prueba
        agregarLibro("Cien años de soledad", "Gabriel García Márquez", "978-8437604947", 5);
        agregarLibro("1984", "George Orwell", "978-0451524935", 3);
        agregarLibro("El Quijote", "Miguel de Cervantes", "978-8424117369", 4);
        agregarLibro("Crimen y castigo", "Fiódor Dostoyevski", "978-8491051258", 2);
        agregarLibro("Orgullo y prejuicio", "Jane Austen", "978-8491051265", 3);
        
        // Usuarios de prueba
        registrarUsuario("María González López", "MG001", "maria.gonzalez@email.com");
        registrarUsuario("Carlos Rodríguez Pérez", "CR002", "carlos.rodriguez@email.com");
        registrarUsuario("Ana Martínez Sánchez", "AM003", "ana.martinez@email.com");
        registrarUsuario("Javier Fernández García", "JF004", "javier.fernandez@email.com");
        registrarUsuario("Laura Díaz Martín", "LD005", "laura.diaz@email.com");
        registrarUsuario("Pedro Sánchez Gómez", "PS006", "pedro.sanchez@email.com");
        registrarUsuario("Sofía Hernández Ruiz", "SH007", "sofia.hernandez@email.com");
        registrarUsuario("David Torres Moreno", "DT008", "david.torres@email.com");
        registrarUsuario("Elena Castro Jiménez", "EC009", "elena.castro@email.com");
        registrarUsuario("Miguel Ángel Navarro", "MAN010", "miguel.navarro@email.com");
    }
    
    private static void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA ===");
            System.out.println("1. Gestión de Libros");
            System.out.println("2. Gestión de Usuarios");
            System.out.println("3. Préstamos y Devoluciones");
            System.out.println("4. Consultas y Reportes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                switch (opcion) {
                    case 1:
                        mostrarMenuLibros();
                        break;
                    case 2:
                        mostrarMenuUsuarios();
                        break;
                    case 3:
                        mostrarMenuPrestamos();
                        break;
                    case 4:
                        mostrarMenuConsultas();
                        break;
                    case 5:
                        System.out.println("¡Gracias por usar el sistema de biblioteca!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                scanner.nextLine(); // Limpiar buffer
                opcion = 0;
            }
        } while (opcion != 5);
    }
    
    private static void mostrarMenuLibros() {
        int opcion;
        do {
            System.out.println("\n=== GESTIÓN DE LIBROS ===");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro");
            System.out.println("3. Listar todos los libros");
            System.out.println("4. Modificar libro");
            System.out.println("5. Eliminar libro");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1:
                        agregarLibroInteractivo();
                        break;
                    case 2:
                        buscarLibroInteractivo();
                        break;
                    case 3:
                        listarLibros();
                        break;
                    case 4:
                        modificarLibroInteractivo();
                        break;
                    case 5:
                        eliminarLibroInteractivo();
                        break;
                    case 6:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                scanner.nextLine();
                opcion = 0;
            }
        } while (opcion != 6);
    }
    
    private static void agregarLibro(String titulo, String autor, String isbn, int cantidad) {
        if (contadorLibros < MAX_LIBROS) {
            titulosLibros[contadorLibros] = titulo;
            autoresLibros[contadorLibros] = autor;
            isbnsLibros[contadorLibros] = isbn;
            cantidadesLibros[contadorLibros] = cantidad;
            estadosLibros[contadorLibros] = true;
            contadorLibros++;
        }
    }
    
    private static void agregarLibroInteractivo() {
        System.out.println("\n--- AGREGAR NUEVO LIBRO ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        
        int cantidad = 0;
        boolean cantidadValida = false;
        while (!cantidadValida) {
            try {
                System.out.print("Cantidad disponible: ");
                cantidad = scanner.nextInt();
                scanner.nextLine();
                if (cantidad > 0) {
                    cantidadValida = true;
                } else {
                    System.out.println("La cantidad debe ser mayor a 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                scanner.nextLine();
            }
        }
        
        agregarLibro(titulo, autor, isbn, cantidad);
        System.out.println("Libro agregado exitosamente!");
    }
    
    private static void buscarLibroInteractivo() {
        System.out.println("\n--- BUSCAR LIBRO ---");
        System.out.println("1. Por título");
        System.out.println("2. Por autor");
        System.out.println("3. Por ISBN");
        System.out.print("Seleccione opción de búsqueda: ");
        
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Ingrese término de búsqueda: ");
            String termino = scanner.nextLine();
            
            boolean encontrado = false;
            for (int i = 0; i < contadorLibros; i++) {
                boolean coincide = false;
                switch (opcion) {
                    case 1:
                        coincide = titulosLibros[i].toLowerCase().contains(termino.toLowerCase());
                        break;
                    case 2:
                        coincide = autoresLibros[i].toLowerCase().contains(termino.toLowerCase());
                        break;
                    case 3:
                        coincide = isbnsLibros[i].equalsIgnoreCase(termino);
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        return;
                }
                
                if (coincide) {
                    mostrarInfoLibro(i);
                    encontrado = true;
                }
            }
            
            if (!encontrado) {
                System.out.println("No se encontraron libros con ese criterio.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número válido.");
            scanner.nextLine();
        }
    }
    
    private static void listarLibros() {
        System.out.println("\n--- LISTADO DE LIBROS ---");
        if (contadorLibros == 0) {
            System.out.println("No hay libros registrados.");
            return;
        }
        
        for (int i = 0; i < contadorLibros; i++) {
            System.out.println("[" + (i + 1) + "] " + titulosLibros[i] + " - " + autoresLibros[i]);
            System.out.println("   ISBN: " + isbnsLibros[i] + " | Disponibles: " + cantidadesLibros[i]);
            System.out.println("   Estado: " + (estadosLibros[i] ? "Disponible" : "No disponible"));
            System.out.println("----------------------------------------");
        }
    }
    
    private static void mostrarInfoLibro(int index) {
        System.out.println("\nTítulo: " + titulosLibros[index]);
        System.out.println("Autor: " + autoresLibros[index]);
        System.out.println("ISBN: " + isbnsLibros[index]);
        System.out.println("Cantidad disponible: " + cantidadesLibros[index]);
        System.out.println("Estado: " + (estadosLibros[index] ? "Disponible" : "No disponible"));
        System.out.println("----------------------------------------");
    }
    
    private static void modificarLibroInteractivo() {
        System.out.println("\n--- MODIFICAR LIBRO ---");
        System.out.print("Ingrese ISBN del libro a modificar: ");
        String isbn = scanner.nextLine();
        
        int index = -1;
        for (int i = 0; i < contadorLibros; i++) {
            if (isbnsLibros[i].equalsIgnoreCase(isbn)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Libro no encontrado.");
            return;
        }
        
        System.out.println("Libro encontrado:");
        mostrarInfoLibro(index);
        
        System.out.println("\n¿Qué desea modificar?");
        System.out.println("1. Título");
        System.out.println("2. Autor");
        System.out.println("3. Cantidad disponible");
        System.out.println("4. Estado");
        System.out.print("Seleccione opción: ");
        
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.print("Nuevo título: ");
                    titulosLibros[index] = scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Nuevo autor: ");
                    autoresLibros[index] = scanner.nextLine();
                    break;
                case 3:
                    System.out.print("Nueva cantidad: ");
                    cantidadesLibros[index] = scanner.nextInt();
                    scanner.nextLine();
                    break;
                case 4:
                    System.out.print("¿Disponible? (true/false): ");
                    estadosLibros[index] = scanner.nextBoolean();
                    scanner.nextLine();
                    break;
                default:
                    System.out.println("Opción no válida.");
                    return;
            }
            
            System.out.println("Libro modificado exitosamente!");
        } catch (InputMismatchException e) {
            System.out.println("Error: Entrada no válida.");
            scanner.nextLine();
        }
    }
    
    private static void eliminarLibroInteractivo() {
        System.out.println("\n--- ELIMINAR LIBRO ---");
        System.out.print("Ingrese ISBN del libro a eliminar: ");
        String isbn = scanner.nextLine();
        
        int index = -1;
        for (int i = 0; i < contadorLibros; i++) {
            if (isbnsLibros[i].equalsIgnoreCase(isbn)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Libro no encontrado.");
            return;
        }
        
        // Verificar si hay préstamos activos para este libro
        boolean tienePrestamos = false;
        for (int i = 0; i < contadorPrestamos; i++) {
            if (estadosPrestamos[i] && isbnsPrestamos[i].equals(isbnsLibros[index])) {
                tienePrestamos = true;
                break;
            }
        }
        
        if (tienePrestamos) {
            System.out.println("No se puede eliminar el libro porque tiene préstamos activos.");
            return;
        }
        
        // Eliminar libro moviendo los elementos
        for (int i = index; i < contadorLibros - 1; i++) {
            titulosLibros[i] = titulosLibros[i + 1];
            autoresLibros[i] = autoresLibros[i + 1];
            isbnsLibros[i] = isbnsLibros[i + 1];
            cantidadesLibros[i] = cantidadesLibros[i + 1];
            estadosLibros[i] = estadosLibros[i + 1];
        }
        
        contadorLibros--;
        System.out.println("Libro eliminado exitosamente!");
    }
    
    private static void mostrarMenuUsuarios() {
        int opcion;
        do {
            System.out.println("\n=== GESTIÓN DE USUARIOS ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Buscar usuario");
            System.out.println("3. Listar todos los usuarios");
            System.out.println("4. Modificar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1:
                        registrarUsuarioInteractivo();
                        break;
                    case 2:
                        buscarUsuarioInteractivo();
                        break;
                    case 3:
                        listarUsuarios();
                        break;
                    case 4:
                        modificarUsuarioInteractivo();
                        break;
                    case 5:
                        eliminarUsuarioInteractivo();
                        break;
                    case 6:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                scanner.nextLine();
                opcion = 0;
            }
        } while (opcion != 6);
    }
    
    private static void registrarUsuario(String nombre, String id, String email) {
        if (contadorUsuarios < MAX_USUARIOS) {
            nombresUsuarios[contadorUsuarios] = nombre;
            idsUsuarios[contadorUsuarios] = id;
            emailsUsuarios[contadorUsuarios] = email;
            prestamosActivosUsuarios[contadorUsuarios] = 0;
            contadorUsuarios++;
        }
    }
    
    private static void registrarUsuarioInteractivo() {
        System.out.println("\n--- REGISTRAR NUEVO USUARIO ---");
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("ID de usuario: ");
        String id = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        // Verificar si el ID ya existe
        for (int i = 0; i < contadorUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(id)) {
                System.out.println("Error: El ID de usuario ya existe.");
                return;
            }
        }
        
        registrarUsuario(nombre, id, email);
        System.out.println("Usuario registrado exitosamente!");
    }
    
    private static void buscarUsuarioInteractivo() {
        System.out.println("\n--- BUSCAR USUARIO ---");
        System.out.print("Ingrese ID o nombre del usuario: ");
        String termino = scanner.nextLine();
        
        boolean encontrado = false;
        for (int i = 0; i < contadorUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(termino) || 
                nombresUsuarios[i].toLowerCase().contains(termino.toLowerCase())) {
                mostrarInfoUsuario(i);
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            System.out.println("Usuario no encontrado.");
        }
    }
    
    private static void listarUsuarios() {
        System.out.println("\n--- LISTADO DE USUARIOS ---");
        if (contadorUsuarios == 0) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        
        for (int i = 0; i < contadorUsuarios; i++) {
            System.out.println("[" + (i + 1) + "] " + nombresUsuarios[i]);
            System.out.println("   ID: " + idsUsuarios[i] + " | Email: " + emailsUsuarios[i]);
            System.out.println("   Préstamos activos: " + prestamosActivosUsuarios[i]);
            System.out.println("----------------------------------------");
        }
    }
    
    private static void mostrarInfoUsuario(int index) {
        System.out.println("\nNombre: " + nombresUsuarios[index]);
        System.out.println("ID: " + idsUsuarios[index]);
        System.out.println("Email: " + emailsUsuarios[index]);
        System.out.println("Préstamos activos: " + prestamosActivosUsuarios[index]);
        System.out.println("----------------------------------------");
    }
    
    private static void modificarUsuarioInteractivo() {
        System.out.println("\n--- MODIFICAR USUARIO ---");
        System.out.print("Ingrese ID del usuario a modificar: ");
        String id = scanner.nextLine();
        
        int index = -1;
        for (int i = 0; i < contadorUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(id)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        
        System.out.println("Usuario encontrado:");
        mostrarInfoUsuario(index);
        
        System.out.println("\n¿Qué desea modificar?");
        System.out.println("1. Nombre");
        System.out.println("2. Email");
        System.out.print("Seleccione opción: ");
        
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.print("Nuevo nombre: ");
                    nombresUsuarios[index] = scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Nuevo email: ");
                    emailsUsuarios[index] = scanner.nextLine();
                    break;
                default:
                    System.out.println("Opción no válida.");
                    return;
            }
            
            System.out.println("Usuario modificado exitosamente!");
        } catch (InputMismatchException e) {
            System.out.println("Error: Entrada no válida.");
            scanner.nextLine();
        }
    }
    
    private static void eliminarUsuarioInteractivo() {
        System.out.println("\n--- ELIMINAR USUARIO ---");
        System.out.print("Ingrese ID del usuario a eliminar: ");
        String id = scanner.nextLine();
        
        int index = -1;
        for (int i = 0; i < contadorUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(id)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        
        if (prestamosActivosUsuarios[index] > 0) {
            System.out.println("No se puede eliminar el usuario porque tiene préstamos activos.");
            return;
        }
        
        // Eliminar usuario moviendo los elementos
        for (int i = index; i < contadorUsuarios - 1; i++) {
            nombresUsuarios[i] = nombresUsuarios[i + 1];
            idsUsuarios[i] = idsUsuarios[i + 1];
            emailsUsuarios[i] = emailsUsuarios[i + 1];
            prestamosActivosUsuarios[i] = prestamosActivosUsuarios[i + 1];
        }
        
        contadorUsuarios--;
        System.out.println("Usuario eliminado exitosamente!");
    }
    


