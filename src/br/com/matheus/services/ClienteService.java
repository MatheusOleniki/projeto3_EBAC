package br.com.matheus.services;

import br.com.matheus.dao.IClienteDAO;
import br.com.matheus.domain.Cliente;
import br.com.matheus.exceptions.DAOException;
import br.com.matheus.exceptions.MaisDeUmRegistroException;
import br.com.matheus.exceptions.TableException;
import br.com.matheus.services.generic.GenericService;

public class ClienteService extends GenericService<Cliente, Long> implements IClienteService{

    public ClienteService(IClienteDAO clienteDAO) {
        super(clienteDAO);
    }



    @Override
    public Cliente buscarPorCPF(Long cpf) throws DAOException {
        try {
            return this.dao.consultar(cpf);
        } catch (MaisDeUmRegistroException | TableException e) {
            e.printStackTrace();
        }
        return null;
    }
}
