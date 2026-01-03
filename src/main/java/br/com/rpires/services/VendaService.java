package br.com.rpires.services;

import br.com.rpires.dao.IVendaDAO;
import br.com.rpires.domain.Venda;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.generic.GenericService;

public class VendaService extends GenericService<Venda, String> implements IVendaService {

    public VendaService(IVendaDAO dao) {
        super(dao);
    }

    @Override
    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException {
        venda.setStatus(Venda.Status.CONCLUIDA);
        super.alterar(venda);
    }

    @Override
    public void excluir(String valor) {
        throw new UnsupportedOperationException("OPERAÇÃO NÃO PERMITIDA");
    }
}
