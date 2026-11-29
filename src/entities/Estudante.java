package entities;

public class Estudante extends Usuario {
    private String curso;
    
    public Estudante(String nome, String id, String email, String curso) {
        super(nome, id, email);
        this.curso = curso;
    }
    
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    
    @Override
    public int getDiasEmprestimo() {
        return 15;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + " | Curso: " + curso + " | Tipo: Estudante";
    }
}
