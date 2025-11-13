import br.com.matheus.dao.IClienteDAO;
import br.com.matheus.domain.Cliente;
import br.com.matheus.exceptions.DAOException;
import br.com.matheus.exceptions.TipoChaveNaoEncontradaException;
import br.com.matheus.services.ClienteService;
import br.com.matheus.services.IClienteService;
import dao.ClienteDaoMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ClienteServiceTest {

    private IClienteService clienteService;

    private Cliente cliente;

    public ClienteServiceTest() {
        IClienteDAO dao = new ClienteDaoMock();
        clienteService = new ClienteService(dao);
    }

    @Before
    public void init() {
        cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("Matheus");
        cliente.setCidade("Paraná");
        cliente.setEnd("End");
        cliente.setEstado("PR");
        cliente.setNumero(10);
        cliente.setTel(1199999999L);
        cliente.setEmail("email@teste.com");

    }

    @Test
    public void pesquisarCliente() throws DAOException {
        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Boolean retorno = clienteService.cadastrar(cliente);

        Assert.assertTrue(retorno);
    }

    @Test
    public void excluirCliente() throws DAOException {
        clienteService.excluir(cliente.getCpf());
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        cliente.setNome("Matheus William");
        clienteService.alterar(cliente);

        Assert.assertEquals("Matheus William", cliente.getNome());
    }
}
