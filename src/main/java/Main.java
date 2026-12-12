import model.Usuario;
import model.Tarefa;
import repository.TarefaRepository;
import service.TarefaService; 

public class Main {
    public static void main(String[] args) {
        
        // 1. Instanciamos as dependências
        TarefaRepository repository = new TarefaRepository();
        TarefaService service = new TarefaService(repository);

        // 2. Criamos um usuário
        Usuario dev = new Usuario("João Silva");

        // 3. Utilizamos o serviço para criar tarefas
        System.out.println("-> Adicionando tarefas...");
        service.criarTarefa("Estudar Java", "Aprender sobre injeção de dependência", dev);
        service.criarTarefa("Fazer o jantar", "Preparar arroz e feijão", dev);
        try {
    service.criarTarefa("", "Essa deve falhar", dev);
} catch (IllegalArgumentException e) {
    System.out.println("Erro esperado: " + e.getMessage());
}

        // 4. Listar tarefas criadas
        System.out.println("\n--- Lista de Tarefas ---");
        for (Tarefa t : service.listarTarefas()) {
            System.out.println(t);
        }

        // 5. Concluir uma tarefa
        System.out.println("\n-> Concluindo a tarefa de ID 1...");
        service.concluirTarefa(1);

        // 6. Listar novamente para ver a alteração
        System.out.println("\n--- Lista de Tarefas (Atualizada) ---");
        for (Tarefa t : service.listarTarefas()) {
            System.out.println(t);
        }
    }
}