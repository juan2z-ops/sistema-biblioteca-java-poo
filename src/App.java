import entities.Livro;
import entities.Estudante;
import entities.Professor;
import entities.Emprestimo;

public class App {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA ===");
        System.out.println("Demonstração de POO\n");
        
        // 1. ENCAPSULAMENTO - Criando livros
        Livro livro1 = new Livro("Java para Iniciantes", "João Silva", "123-456");
        Livro livro2 = new Livro("POO Avançada", "Maria Santos", "789-012");
        
        System.out.println("1. 📚 ENCAPSULAMENTO - Livros criados:");
        System.out.println("   " + livro1.getInfo());
        System.out.println("   " + livro2.getInfo());
        
        // 2. HERANÇA - Criando usuários
        Estudante estudante = new Estudante("Carlos", "E001", "carlos@email.com", "Engenharia");
        Professor professor = new Professor("Dr. Silva", "P001", "silva@email.com", "Computação");
        
        System.out.println("\n2. 👨‍🎓 HERANÇA - Usuários criados:");
        System.out.println("   " + estudante.getInfo());
        System.out.println("   " + professor.getInfo());
        
        // 3. POLIMORFISMO - Mesmo método, comportamentos diferentes
        System.out.println("\n3. 🔄 POLIMORFISMO - Dias de empréstimo:");
        System.out.println("   Estudante: " + estudante.getDiasEmprestimo() + " dias");
        System.out.println("   Professor: " + professor.getDiasEmprestimo() + " dias");
        
        // 4. INTERFACE - Notificações
        System.out.println("\n4. 📧 INTERFACE - Sistema de notificações:");
        
        // 5. ASSOCIAÇÃO - Empréstimos
        System.out.println("\n5. 🔗 ASSOCIAÇÃO - Realizando empréstimos:");
        
        Emprestimo emprestimo1 = new Emprestimo(livro1, estudante);
        System.out.println("   " + emprestimo1.getInfo());
        
        Emprestimo emprestimo2 = new Emprestimo(livro2, professor);
        System.out.println("   " + emprestimo2.getInfo());
        
        // 6. Demonstração de status dos livros
        System.out.println("\n6. 📊 Status dos livros após empréstimos:");
        System.out.println("   " + livro1.getInfo());
        System.out.println("   " + livro2.getInfo());
        
        // 7. Devolução
        System.out.println("\n7. 🔄 Devolução de livros:");
        emprestimo1.devolver();
        System.out.println("   " + livro1.getInfo());
        
        System.out.println("\n=== SISTEMA FINALIZADO ===");
    }
}
