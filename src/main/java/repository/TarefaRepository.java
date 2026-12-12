package repository;

import model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaRepository {
    
    private List<Tarefa> bancoDeDados = new ArrayList<>();
    private int contadorId = 1;

    public int gerarId() {
        return contadorId++;
    }

    public void salvarTarefa(Tarefa tarefa) {
        bancoDeDados.add(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return bancoDeDados;
    }
}