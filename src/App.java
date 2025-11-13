import java.util.Scanner;

public class App {
    
    static String nombreProducto = "N/A", estadoStock = "N/A";
    static double precioProducto = 0.0, valorIntentario= 0.0;
    static int cantidadProducto = 0;
        
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Ingrese su opción:");
            
            switch(opcion){
                case 1: 
                     //Registrar producto
                        registrarProducto(sc);
                    break;
                case 2:
                    // Mostar datos del producto
                    mostrarProducto();
                    break;
                case 3:
                    //Calcular promedio inventario
                    calcularValorinventario();
                    break;
                case 4:
                    //Mostrar resultado completo producto
                    mostrarResumenproducto();
                    setStock();
                    break;
                case 5:
                    //Limpiar datos producto
                    limpiarDatosproducto();                    
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }
        }while(opcion != 0);

        sc.close();
    }

    static void mostrarMenu(){
        System.out.println("\n--- Gestión de productos ---");
        System.out.println("1. Registrar nuevo producto");
        System.out.println("2. Mostrar información del producto actual");
        System.out.println("3. Calcular valor total del inventario");
        System.out.println("4. Mostrar resumen completo del producto");
        System.out.println("5. Limpiar datos del producto actual");
        System.out.println("0. Salir");
    }

    static int leerEntero(Scanner sc, String mensaje){
        int numero;
        System.out.print(mensaje);
        numero = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer
        return numero;
    }

    static void registrarProducto(Scanner sc) {
        
        nombreProducto = validarNombreproducto(sc);        
        cantidadProducto = leerCantidad(sc, "Ingrese la cantidad: ");
        precioProducto = leerPrecio(sc, "Ingrese el precio: ");        
        
        System.out.println("Datos del producto registrados correctamente.");
    }

    static String validarNombreproducto(Scanner sc) {
        String nombreproductoInput;
        while (true) {
            System.out.print("Ingrese el nombre del producto: ");
            nombreproductoInput = sc.nextLine().trim();
            if (!nombreproductoInput.isEmpty()) {
                break;
            } else {
                System.out.print("El nombre del producto no puede ser vacío. ");
            }
        }
        return nombreproductoInput;
    }

    static int leerCantidad(Scanner sc, String mensaje){
            int cantidad;
            while(true){
                System.out.print(mensaje);
                cantidad = sc.nextInt();
                
                if(validarCantidad(cantidad)){
                    break;
                } else {
                    System.out.println("Cantidad no válida. Debe ser mayor o igual a 0.");
                }
            }
            return cantidad;
    }

    static double leerPrecio(Scanner sc, String mensaje){
            double precio;
            while(true){
                System.out.print(mensaje);
                precio = sc.nextDouble();
                
                if(validarPrecio(precio)){
                    break;
                } else {
                    System.out.println("Precio no válido. Debe ser mayor a 0");
                }
            }
            return precio;
    }

    static boolean validarCantidad(int cantidad){
        return cantidad >= 0;
    }

    static boolean validarPrecio(double precio){
        return precio > 0;
    }    

    static void mostrarProducto() {
        if (nombreProducto.equals("N/A")) {
            System.out.println("No hay datos de producto registrados actualmente.");
        } else {
            System.out.println("Nombre del producto: " + nombreProducto);
            System.out.println("Cantidad producto: " + cantidadProducto);
            System.out.println("Precio producto: " + precioProducto);

        }
    }

        static void calcularValorinventario() {
        if (nombreProducto.equals("N/A")) {
            System.out.println("No hay datos de producto registrados actualmente.");
        } else {
            valorIntentario = precioProducto * cantidadProducto;
            System.out.printf("Valor inventario: %.2f%n",valorIntentario);
        }
    }

    static void setStock() {
        if (cantidadProducto < 5){
            estadoStock = "Stock bajo";
        } else {
            if (cantidadProducto >= 5 && cantidadProducto <= 20 ){
                estadoStock = "Stock medio";
            }else {
                estadoStock = "Stock alto";
            }                     
        }        
        System.out.println("Estado: " + estadoStock);
    }

    static void limpiarDatosproducto() {
        nombreProducto = "N/A";
        estadoStock = "N/A";
        precioProducto = 0.0;
        valorIntentario= 0.0;
        cantidadProducto = 0;   
        
        System.out.println("Los datos del producto fueron borrado exitosamente. ");
    }

    static void mostrarResumenproducto(){
        System.out.println("\n--- Resumen completo de productos ---");
        System.out.println("Nombre producto: " + nombreProducto);
        System.out.println("Precio unitario producto: " + precioProducto);
        System.out.println("cantidad en inventario: " + cantidadProducto);
        System.out.println("Valor total inventario: " + valorIntentario);
        System.out.println("Precio unitario producto: "+ precioProducto);
    } 
}
