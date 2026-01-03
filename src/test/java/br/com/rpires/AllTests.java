package br.com.rpires;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

import br.com.rpires.VendaServiceTest;

@RunWith(Suite.class)
@Suite.SuiteClasses({
		ClienteServiceTest.class,
		ClienteDAOTest.class,
		ProdutoServiceTest.class,
		ProdutoDAOTest.class,
		VendaDAOTest.class,
		VendaServiceTest.class // Adicionar VendaServiceTest
})
public class AllTests {

}
