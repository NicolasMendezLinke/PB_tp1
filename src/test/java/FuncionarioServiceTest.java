import org.example.model.Funcionario;
import org.example.service.FuncionarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioServiceTest {

    private FuncionarioService service;

    @BeforeEach
    void setUp() {
        service = new FuncionarioService();
    }

    @Test
    void deveCadastrarEBuscarFuncionario() {
        Funcionario f = new Funcionario(1, "Nicolas", 3000.0);
        service.cadastrar(f);

        Funcionario resultado = service.buscar(1);

        assertNotNull(resultado);
        assertEquals("Nicolas", resultado.getNome());
        assertEquals(3000.0, resultado.getSalario());
    }

    @Test
    void deveListarFuncionarios() {
        service.cadastrar(new Funcionario(1, "Nicolas", 3000.0));
        service.cadastrar(new Funcionario(2, "Edward", 4000.0));

        List<Funcionario> lista = service.listar();

        assertEquals(2, lista.size());
    }

    @Test
    void deveAtualizarFuncionario() {
        Funcionario f = new Funcionario(1, "Nicolas", 3000.0);
        service.cadastrar(f);

        Funcionario atualizado = new Funcionario(1, "Nicolas Martins", 3500.0);
        service.atualizar(atualizado);

        Funcionario resultado = service.buscar(1);

        assertEquals("Nicolas Martins", resultado.getNome());
        assertEquals(3500.0, resultado.getSalario());
    }

    @Test
    void deveRemoverFuncionario() {
        service.cadastrar(new Funcionario(1, "Nicolas", 3000.0));
        service.remover(1);

        assertNull(service.buscar(1));
        assertTrue(service.listar().isEmpty());
    }
}
