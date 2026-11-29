package entities;

import interfaces.Notificavel;

public abstract class Usuario implements Notificavel {
    private String nome;
    private String id;
    private String email;
    
    public Usuario(String nome, String id, String email) {
        this.nome = nome;
        this.id = id;
        this.email = email;
    }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public void receberNotificacao(String mensagem) {
        System.out.println("Notificação para " + nome + " (" + email + "): " + mensagem);
    }
    
    public abstract int getDiasEmprestimo();
    
    public String getInfo() {
        return "Usuário: " + nome + " | ID: " + id + " | Email: " + email;
    }
}
