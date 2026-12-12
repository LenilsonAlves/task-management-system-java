package model;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private Usuario usuario;
    private boolean concluida;

    public Tarefa(int id, String titulo, String descricao, Usuario usuario) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.usuario = usuario;
        this.concluida = false; // Tarefa começa como pendente
    }

    public int getId() {
        return id;
    }

    public boolean isConcluida() {
    return concluida;
}

    public void concluir() {
        this.concluida = true;
    }

    // Sobrescrito para imprimir bonitinho no console
    @Override
    public String toString() {
        String status = concluida ? "[X]" : "[ ]";
        return id + " " + status + " " + titulo + " - " + descricao + " (Responsável: " + usuario.getNome() + ")";
    }
}
