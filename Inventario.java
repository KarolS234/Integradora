import java.util.Scanner;

public class Inventario {
    static Scanner sc = new Scanner(System.in);
    static Producto[] productos = new Producto[100];
    static int cantidadActual = 0;

    public static void main(String[] args) {
        if (!login()) {
            System.out.println("Contrasena incorrecta. Fin del programa.");
            return;
        }

        int opcion = 0;
        while (opcion != 7) {
            mostrarResumen();
            mostrarMenu();
            opcion = pedirEnteroPositivo("Elige una opcion: ");

            if (opcion == 1) {
                registrarProducto();
            } else if (opcion == 2) {
                buscarProducto();
            } else if (opcion == 3) {
                actualizarProducto();
            } else if (opcion == 4) {
                eliminarProducto();
            } else if (opcion == 5) {
                venderProducto();
            } else if (opcion == 6) {
                mostrarInventario();
            } else if (opcion == 7) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opcion invalida (1 a 7).");
            }
        }
    }

    // Login
    public static boolean login() {
        System.out.println("=== LOGIN ===");
        System.out.print("Ingresa la contrasena (1234): ");
        String clave = sc.nextLine();
        return clave.equals("1234");
    }

    // Menu
    public static void mostrarMenu() {
        System.out.println("\n1.- Registrar producto");
        System.out.println("2.- Buscar producto");
        System.out.println("3.- Actualizar producto");
        System.out.println("4.- Eliminar producto");
        System.out.println("5.- Vender producto");
        System.out.println("6.- Mostrar inventario");
        System.out.println("7.- Salir");
    }

    public static void mostrarResumen() {
        double total = 0;
        System.out.println("\n--- RESUMEN ---");
        for (int i = 0; i < cantidadActual; i++) {
            total = total + (productos[i].precio * productos[i].cantidad);
            if (productos[i].cantidad <= 5) {
                System.out.println("ALERTA pocas existencias: " + productos[i].nombre +
                        " (quedan " + productos[i].cantidad + ")");
            }
        }
        System.out.println("Valor total del inventario: $" + total);
    }

    // Operaciones
    public static void registrarProducto() {
        if (cantidadActual >= productos.length) {
            System.out.println("El inventario esta lleno.");
            return;
        }

        int id = pedirEnteroPositivo("ID: ");
        if (buscarIndicePorId(id) != -1) {
            System.out.println("Ese ID ya existe.");
            return;
        }

        String nombre = pedirLetras("Nombre: ");
        double precio = pedirPrecioPositivo("Precio: ");
        int cant = pedirEnteroPositivo("Cantidad: ");
        System.out.print("Caracteristicas: ");
        String caract = sc.nextLine();

        productos[cantidadActual] = new Producto(id, nombre, precio, cant, caract);
        cantidadActual++;
        System.out.println("Producto guardado.");
    }

    public static void buscarProducto() {
        System.out.print("Nombre a buscar: ");
        String busco = sc.nextLine().toLowerCase();
        boolean hay = false;

        for (int i = 0; i < cantidadActual; i++) {
            if (productos[i].nombre.toLowerCase().contains(busco)) {
                mostrarProducto(productos[i]);
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No se encontro el producto.");
        }
    }

    public static void actualizarProducto() {
        int id = pedirEnteroPositivo("ID del producto a actualizar: ");
        int pos = buscarIndicePorId(id);
        if (pos == -1) {
            System.out.println("ID no encontrado.");
            return;
        }

        productos[pos].nombre = pedirLetras("Nuevo nombre: ");
        productos[pos].precio = pedirPrecioPositivo("Nuevo precio: ");
        productos[pos].cantidad = pedirEnteroPositivo("Nueva cantidad: ");
        System.out.println("Producto actualizado.");
    }

    public static void eliminarProducto() {
        int id = pedirEnteroPositivo("ID del producto a eliminar: ");
        int pos = buscarIndicePorId(id);
        if (pos == -1) {
            System.out.println("ID no encontrado.");
            return;
        }

        for (int i = pos; i < cantidadActual - 1; i++) {
            productos[i] = productos[i + 1];
        }
        productos[cantidadActual - 1] = null;
        cantidadActual--;
        System.out.println("Producto eliminado.");
    }

    public static void venderProducto() {
        int id = pedirEnteroPositivo("ID del producto a vender: ");
        int pos = buscarIndicePorId(id);
        if (pos == -1) {
            System.out.println("ID no encontrado.");
            return;
        }

        int vender = pedirEnteroPositivo("Cantidad a vender: ");
        if (vender > productos[pos].cantidad) {
            System.out.println("No hay suficientes existencias. Disponibles: " + productos[pos].cantidad);
        } else {
            productos[pos].cantidad = productos[pos].cantidad - vender;
            System.out.println("Venta hecha. Total: $" + (vender * productos[pos].precio));
        }
    }

    public static void mostrarInventario() {
        System.out.println("\n--- INVENTARIO COMPLETO ---");
        if (cantidadActual == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (int i = 0; i < cantidadActual; i++) {
            System.out.print((i + 1) + ". ");
            mostrarProducto(productos[i]);
        }
    }

    // Validaciones
    public static int buscarIndicePorId(int id) {
        for (int i = 0; i < cantidadActual; i++) {
            if (productos[i].id == id) {
                return i;
            }
        }
        return -1;
    }

    public static void mostrarProducto(Producto p) {
        double subtotal = p.precio * p.cantidad;
        System.out.println("ID: " + p.id + " | Nombre: " + p.nombre +
                " | Precio: $" + p.precio + " | Cantidad: " + p.cantidad +
                " | Subtotal: $" + subtotal +
                " | Caracteristicas: " + p.caracteristicas);
    }

    public static int pedirEnteroPositivo(String mensaje) {
        int num = 0;
        while (num <= 0) {
            System.out.print(mensaje);
            try {
                num = Integer.parseInt(sc.nextLine());
                if (num <= 0) {
                    System.out.println("Debe ser mayor que 0.");
                }
            } catch (Exception e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
        return num;
    }
//Validaciones
    public static double pedirPrecioPositivo(String mensaje) {
        double precio = 0;
        while (precio <= 0) {
            System.out.print(mensaje);
            try {
                precio = Double.parseDouble(sc.nextLine());
                if (precio <= 0) {
                    System.out.println("El precio debe ser mayor que 0.");
                }
            } catch (Exception e) {
                System.out.println("Ingresa un precio valido.");
            }
        }
        return precio;
    }

    public static String pedirLetras(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            boolean soloLetras = texto.length() > 0;

            for (int i = 0; i < texto.length(); i++) {
                char c = texto.charAt(i);
                if (!Character.isLetter(c) && c != ' ') {
                    soloLetras = false;
                }
            }

            if (soloLetras) {
                return texto;
            } else {
                System.out.println("Solo se permiten letras.");
            }
        }
    }
}
