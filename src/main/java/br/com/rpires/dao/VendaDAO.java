package br.com.rpires.dao;

import java.util.Collection;

import br.com.rpires.domain.Venda;
import br.com.rpires.domain.Venda.Status;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;

public class VendaDaoMock implements IVendaDAO {

    @Override
    public Boolean cadastrar(Venda entity) throws TipoChaveNaoEncontradaException {
        return true;
    }

    @Override
    public void excluir(String valor) {
        // Mock - não faz nada
    }

    @Override
    public void alterar(Venda entity) throws TipoChaveNaoEncontradaException {
        // Mock - não faz nada
    }

    @Override
    public Venda consultar(String valor) {
        Venda venda = new Venda();
        venda.setCodigo(valor);
        venda.setStatus(Status.INICIADA);
        return venda;
    }

    @Override
    public Collection<Venda> buscarTodos() {
        return null;
    }

    @Override
    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException {
        venda.setStatus(Status.CONCLUIDA);
    }
}
