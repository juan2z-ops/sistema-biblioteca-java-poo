package entities;

public class Professor extends Usuario {
    private String departamento;
    
    public Professor(String nome, String id, String email, String departamento) {
        super(nome, id, email);
        this.departamento = departamento;
    }
    
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    
    @Override
    public int getDiasEmprestimo() {
        return 30;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + " | Departamento: " + departamento + " | Tipo: Professor";
    }
}
