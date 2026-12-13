package zona_fit.datos;

import zona_fit.conexion.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;

public class ClienteDAOimpl implements IClienteDAO{
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();

        cliente.setId(rs.getInt("id"));
        cliente.setNombre(rs.getString("nombre"));
        cliente.setApellido(rs.getString("apellido"));
        cliente.setMembresia(rs.getInt("membresia"));

        return cliente;
    }

    @Override
    public List<Cliente> listarCliente() throws SQLException{
        List<Cliente> clientes = new ArrayList<>();
        String obtenerTodo = "SELECT * FROM cliente";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(obtenerTodo);
             ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                Cliente cliente = mapearCliente(rs);
                clientes.add(cliente);
            }
        }
        return clientes;
    }

    @Override
    public Cliente buscarClientePorId(Integer id) throws SQLException, IllegalArgumentException{
        if(id == null){
            throw new IllegalArgumentException();
        }

        String buscarPorId = "SELECT * FROM cliente WHERE id = ?";
        try (Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(buscarPorId)){
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    Cliente cliente = mapearCliente(rs);
                    return cliente;
                }
            }
        }
        return null;
    }

    @Override
    public boolean insertarCliente(Cliente cliente) throws SQLException, IllegalArgumentException{
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser null");
        }

        String guardar = "INSERT INTO cliente(nombre, apellido, membresia) VALUES(?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(guardar)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setInt(3, cliente.getMembresia());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean modificarCliente(Cliente cliente) throws SQLException, IllegalArgumentException{
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser null");
        }

        String modificar = "UPDATE cliente " +
                "SET nombre = COALESCE(?, nombre), " +
                "apellido = COALESCE(?, apellido), " +
                "membresia = COALESCE(?, membresia) " +
                "WHERE id = ? ";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(modificar)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setObject(3, cliente.getMembresia(), java.sql.Types.INTEGER);
            ps.setInt(4, cliente.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminarCliente(Integer id) throws SQLException, IllegalArgumentException{
        if(id == null){
            throw new IllegalArgumentException();
        }

        String eliminar = "DELETE FROM cliente WHERE id = ?";
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(eliminar)){
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
