package br.com.rpires;

import java.math.BigDecimal;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import br.com.rpires.dao.ClienteDaoMock;
import br.com.rpires.dao.IClienteDAO;
import br.com.rpires.dao.IProdutoDAO;
import br.com.rpires.dao.IVendaDAO;
import br.com.rpires.dao.ProdutoDaoMock;
import br.com.rpires.dao.VendaDaoMock;
import br.com.rpires.domain.Cliente;
import br.com.rpires.domain.Produto;
import br.com.rpires.domain.Venda;
import br.com.rpires.domain.Venda.Status;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.ClienteService;
import br.com.rpires.services.IClienteService;
import br.com.rpires.services.IProdutoService;
import br.com.rpires.services.IVendaService;
import br.com.rpires.services.ProdutoService;
import br.com.rpires.services.VendaService;

public class VendaServiceTest {

    private IVendaService vendaService;
    private IClienteService clienteService;
    private IProdutoService produtoService;
    private Cliente cliente;
    private Produto produto;

    public VendaServiceTest() {
        IVendaDAO vendaDao = new VendaDaoMock();
        vendaService = new VendaService(vendaDao);

        IClienteDAO clienteDao = new ClienteDaoMock();
        clienteService = new ClienteService(clienteDao);

        IProdutoDAO produtoDao = new ProdutoDaoMock();
        produtoService = new ProdutoService(produtoDao);
    }

    @Before
    public void init() {
        cliente = new Cliente();
        cliente.setCpf(12312312312L);
        cliente.setNome("Rodrigo");

        produto = new Produto();
        produto.setCodigo("A1");
        produto.setNome("Produto 1");
        produto.setValor(BigDecimal.TEN);
    }

    @Test
    public void pesquisarVenda() {
        Venda venda = vendaService.consultar("V1");
        Assert.assertNotNull(venda);
    }

    @Test
    public void salvarVenda() throws TipoChaveNaoEncontradaException {
        Venda venda = new Venda();
        venda.setCodigo("V1");
        venda.setCliente(cliente);
        venda.setStatus(Status.INICIADA);

        Boolean retorno = vendaService.cadastrar(venda);
        Assert.assertTrue(retorno);
    }

    @Test
    public void finalizarVenda() throws TipoChaveNaoEncontradaException {
        Venda venda = new Venda();
        venda.setCodigo("V2");
        venda.setCliente(cliente);
        venda.setStatus(Status.INICIADA);

        vendaService.cadastrar(venda);
        vendaService.finalizarVenda(venda);

        Assert.assertEquals(Status.CONCLUIDA, venda.getStatus());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void tentarExcluirVenda() {
        vendaService.excluir("V1");
    }
}
