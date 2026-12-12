package service;

import model.Tarefa;
import model.Usuario;
import repository.TarefaRepository;
import java.util.List;

public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public Tarefa criarTarefa(String titulo, String descricao, Usuario usuario) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título inválido.");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário é obrigatório.");
        }

        int id = repository.gerarId();
        Tarefa tarefa = new Tarefa(id, titulo, descricao, usuario);
        repository.salvarTarefa(tarefa);
        return tarefa;
    }

    public List<Tarefa> listarTarefas() {
        return List.copyOf(repository.listarTarefas());
    }

    public void concluirTarefa(int id) {
        for (Tarefa tarefa : repository.listarTarefas()) {
            if (tarefa.getId() == id) {
                tarefa.concluir();
                return;
            }
        }
        throw new IllegalArgumentException("Tarefa não encontrada: " + id);
    }
}