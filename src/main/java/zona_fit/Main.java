package zona_fit;

import zona_fit.datos.ClienteDAOimpl;
import zona_fit.datos.IClienteDAO;
import zona_fit.dominio.Cliente;

import java.sql.SQLException;
import java.util.*;
import java.util.stream.IntStream;

public class Main {
    private final Scanner leer = new Scanner(System.in);
    private boolean actualizarDatoClientes;
    private List<Cliente> clientes;
    private IClienteDAO clienteDAO;

    public Main(){
        actualizarDatoClientes = true;
        clientes = new ArrayList<Cliente>();
        clienteDAO = new ClienteDAOimpl();
    }

    public static void main(String[] args) {
        Main m = new Main();
        m.zonaFitApp();
    }

    private void zonaFitApp(){
        int opcion = 0;
        Integer id;
        Cliente clienteEncontrado;

        List<String> opciones = Arrays.asList("Agregar", "Modificar", "Buscar", "Eliminar", "Listar", "Salir");
        List<String> opcionesParaModificar = Arrays.asList("Nombre", "Apellido", "Membresia", "Salir");

        do {
            try {
                actualizarDato();
                System.out.println("*** Menu ***");
                mostrarOpciones(opciones);
                opcion = leerInt("Respuesta: ");

                switch (opcion) {
                    case 1 -> {
                        Cliente nuevoCliente = new Cliente();
                        nuevoCliente.setNombre(leerString("Ingrese nombre: "));
                        nuevoCliente.setApellido(leerString("Ingrese apellido: "));
                        nuevoCliente.setMembresia(leerInt("Ingrese membresia: "));
                        clienteDAO.insertarCliente(nuevoCliente);

                        System.out.println("Cliente cargado exitosamente");
                        actualizarDatoClientes = true;
                    }

                   case 2 -> {
                        clienteEncontrado = buscarCliente();
                        if (clienteEncontrado != null) {
                            mostrarOpciones(opcionesParaModificar);
                            int opcionAModificar = leerInt("Respuesta: ");
                            Cliente clienteModicar = new Cliente(clienteEncontrado.getId());

                            boolean huboCambio = false;
                            switch (opcionAModificar) {
                                case 1 -> {
                                    clienteModicar.setNombre(leerString("Ingrese nombre: "));
                                    huboCambio = true;
                                }
                                case 2 -> {
                                    clienteModicar.setApellido(leerString("Ingrese apellido: "));
                                    huboCambio = true;
                                }
                                case 3 -> {
                                    clienteModicar.setMembresia(leerInt("Ingrese membresia: "));
                                    huboCambio = true;
                                }
                                default -> System.out.println("Volviendo al menu principal.");
                            }

                            if (huboCambio) {
                                boolean actualizado = clienteDAO.modificarCliente(clienteModicar);
                                System.out.println(actualizado ? "Cliente modificado." : "No se pudo modificar.");
                                actualizarDatoClientes = true;
                            }
                        } else {
                            System.out.println("El cliente no existe.");
                        }
                    }

                    case 3 -> {
                        clienteEncontrado = buscarCliente();

                        if (clienteEncontrado != null) {
                            clienteEncontrado.mostrar();
                        } else {
                            System.out.println("No se encontro el cliente.");
                        }
                    }

                    case 4 -> {
                        clienteEncontrado = buscarCliente();

                        if (clienteEncontrado != null) {
                            if(clienteDAO.eliminarCliente(clienteEncontrado.getId())) {
                                actualizarDatoClientes = true;
                                System.out.println("Cliente eliminado exitosamente.");
                            }
                        } else {
                            System.out.println("El cliente no existe.");
                        }
                    }

                    case 5 -> {
                        clientes.forEach(Cliente::mostrar);
                        }

                    default -> System.out.println("Cerrando programa.");
                }
            }catch (SQLException | IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }while (opcion != opciones.size());
    }

    private Cliente buscarCliente(){
        System.out.println("**** Buscar cliente ****");
        int id = leerInt("Ingrese id: ");

        return clientes.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private void mostrarOpciones(List<String> opciones){
        IntStream.range(0, opciones.size())
                .forEach(i -> System.out.println((i + 1) + "_ " + opciones.get(i)));
    }

    private String leerString(String mensaje){
        System.out.print(mensaje);
        return leer.nextLine();
    }

    private Integer leerInt(String mensaje){
        while(true){
            try {
                return Integer.parseInt(leerString(mensaje));
            }catch (NumberFormatException e){
                System.out.println("Error: no es un numero.");
            }
        }
    }

    private void actualizarDato() throws SQLException{
        if(actualizarDatoClientes){
            clientes = clienteDAO.listarCliente();
            actualizarDatoClientes = false;
        }
    }
}