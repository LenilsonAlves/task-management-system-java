package service;

import model.Tarefa;
import model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.TarefaRepository;

import static org.junit.jupiter.api.Assertions.*;

class TarefaServiceTest {

    private TarefaService service;
    private Usuario usuario;

    @BeforeEach
    void preparar() {
        service = new TarefaService(new TarefaRepository());
        usuario = new Usuario("João Silva");
    }

    @Test
    void deveCriarTarefaValidaEListarEla() {
        service.criarTarefa("Estudar Java", "Aprender JUnit", usuario);

        assertEquals(1, service.listarTarefas().size());
    }

    @Test
    void deveLancarExcecaoQuandoTituloForVazio() {
        assertThrows(IllegalArgumentException.class,
                () -> service.criarTarefa("", "Sem título", usuario));

        assertTrue(service.listarTarefas().isEmpty());
    }

    @Test
    void deveConcluirTarefaExistente() {
        Tarefa tarefa = service.criarTarefa("Estudar Java", "Aprender JUnit", usuario);

        service.concluirTarefa(tarefa.getId());

        assertTrue(tarefa.isConcluida());
    }

        @Test
    void deveLancarExcecaoQuandoTituloForNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> service.criarTarefa(null, "Sem título", usuario));
    }

    @Test
    void deveLancarExcecaoQuandoTituloTiverSoEspacos() {
        assertThrows(IllegalArgumentException.class,
                () -> service.criarTarefa("   ", "Só espaços", usuario));
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioForNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> service.criarTarefa("Estudar Java", "Sem dono", null));
    }

    @Test
    void deveLancarExcecaoAoConcluirTarefaInexistente() {
        assertThrows(IllegalArgumentException.class,
                () -> service.concluirTarefa(99));
    }

    @Test
    void deveGerarIdsDiferentesParaCadaTarefa() {
        Tarefa primeira = service.criarTarefa("Tarefa um", "Primeira", usuario);
        Tarefa segunda = service.criarTarefa("Tarefa dois", "Segunda", usuario);

        assertNotEquals(primeira.getId(), segunda.getId());
    }
}