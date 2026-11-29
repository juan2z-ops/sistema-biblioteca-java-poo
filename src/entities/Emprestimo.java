package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    
    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = dataEmprestimo.plusDays(usuario.getDiasEmprestimo());
        
        livro.setDisponivel(false);
        
        usuario.receberNotificacao("Empréstimo realizado: " + livro.getTitulo() + 
                                 ". Devolução até: " + formatarData(dataDevolucao));
    }
    
    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    
    public void devolver() {
        livro.setDisponivel(true);
        usuario.receberNotificacao("Livro devolvido: " + livro.getTitulo());
    }
    
    private String formatarData(LocalDate data) {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
    
    public String getInfo() {
        return "Empréstimo: " + livro.getTitulo() + 
               " | Usuário: " + usuario.getNome() +
               " | Data Devolução: " + formatarData(dataDevolucao);
    }
}
