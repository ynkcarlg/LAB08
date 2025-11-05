import java.util.ArrayList;

abstract class Funcionario {
    String nome, matricula;
    Funcionario(String nome, String matricula) {
        this.nome = nome; this.matricula = matricula;
    }
    abstract double calcularSalario();
    abstract void realizarTarefa();
}

class Gerente extends Funcionario {
    double salarioBase, bonus;
    Gerente(String nome, String matricula, double salarioBase, double bonus) {
        super(nome, matricula);
        this.salarioBase = salarioBase; this.bonus = bonus;
    }
    double calcularSalario() { return salarioBase + bonus; }
    void realizarTarefa() { System.out.println("Gerente " + nome + " está gerenciando a equipe."); }
}

class Desenvolvedor extends Funcionario {
    double salarioBase;
    int anosExperiencia;
    String linguagemPreferida;
    Desenvolvedor(String nome, String matricula, double salarioBase, int anosExperiencia, String linguagemPreferida) {
        super(nome, matricula);
        this.salarioBase = salarioBase; this.anosExperiencia = anosExperiencia; this.linguagemPreferida = linguagemPreferida;
    }
    double calcularSalario() { return salarioBase + (salarioBase * 0.1 * anosExperiencia); }
    void realizarTarefa() { System.out.println("Desenvolvedor " + nome + " está codificando em " + linguagemPreferida + "."); }
}

class Estagiario extends Funcionario {
    double bolsaAuxilio;
    Estagiario(String nome, String matricula, double bolsaAuxilio) {
        super(nome, matricula);
        this.bolsaAuxilio = bolsaAuxilio;
    }
    double calcularSalario() { return bolsaAuxilio; }
    void realizarTarefa() { System.out.println("Estagiário " + nome + " está aprendendo e auxiliando."); }
}

public class Exercicio4 {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Ana", "001", 7000, 1500));
        funcionarios.add(new Desenvolvedor("Bruno", "002", 5000, 3, "Java"));
        funcionarios.add(new Estagiario("Carlos", "003", 1800));
        for (Funcionario f : funcionarios) {
            System.out.println("Funcionário: " + f.nome);
            System.out.println("Salário: R$" + f.calcularSalario());
            f.realizarTarefa();
            System.out.println("------------------------");
        }
    }
}
