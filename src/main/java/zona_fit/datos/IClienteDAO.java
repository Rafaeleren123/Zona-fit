package zona_fit.datos;

import java.sql.SQLException;
import java.util.List;
import zona_fit.dominio.Cliente;

public interface IClienteDAO {
    List<Cliente> listarCliente() throws SQLException;
    Cliente buscarClientePorId(Integer id) throws SQLException, IllegalArgumentException;
    boolean insertarCliente(Cliente cliente) throws SQLException, IllegalArgumentException;
    boolean modificarCliente(Cliente cliente) throws SQLException, IllegalArgumentException;
    boolean eliminarCliente(Integer id) throws SQLException, IllegalArgumentException;
}
