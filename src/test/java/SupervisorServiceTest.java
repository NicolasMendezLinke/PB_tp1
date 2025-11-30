import org.example.model.Supervisor;
import org.example.service.SupervisorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupervisorServiceTest {

    private SupervisorService service;

    @BeforeEach
    void setUp() {
        service = new SupervisorService();
    }

    @Test
    void deveCadastrarEBuscarSupervisor() {
        Supervisor s = new Supervisor(1, "Nick", 5000.0, "TI");
        service.cadastrar(s);

        Supervisor resultado = service.buscar(1);

        assertNotNull(resultado);
        assertEquals("Nick", resultado.getNome());
        assertEquals("TI", resultado.getDepartamento());
    }

    @Test
    void deveListarSupervisores() {
        service.cadastrar(new Supervisor(1, "Nick", 5000.0, "TI"));
        service.cadastrar(new Supervisor(2, "Eduardo", 6000.0, "RH"));

        List<Supervisor> lista = service.listar();

        assertEquals(2, lista.size());
    }

    @Test
    void deveAtualizarSupervisor() {
        Supervisor s = new Supervisor(1, "Nick", 5000.0, "TI");
        service.cadastrar(s);

        Supervisor atualizado = new Supervisor(1, "Nick Mendez", 5500.0, "Engenharia");
        service.atualizar(atualizado);

        Supervisor resultado = service.buscar(1);

        assertEquals("Nick Mendez", resultado.getNome());
        assertEquals(5500.0, resultado.getSalario());
        assertEquals("Engenharia", resultado.getDepartamento());
    }

    @Test
    void deveRemoverSupervisor() {
        service.cadastrar(new Supervisor(1, "Nick", 5000.0, "TI"));
        service.remover(1);

        assertNull(service.buscar(1));
        assertTrue(service.listar().isEmpty());
    }
}

