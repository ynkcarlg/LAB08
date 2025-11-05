import java.util.ArrayList;

abstract class Forma {
    abstract double calcularArea();
    abstract void desenhar();
}

class Circulo extends Forma {
    double raio;
    Circulo(double raio) { this.raio = raio; }
    double calcularArea() { return Math.PI * raio * raio; }
    void desenhar() { System.out.println("Desenhando um círculo de raio " + raio); }
}

class Quadrado extends Forma {
    double lado;
    Quadrado(double lado) { this.lado = lado; }
    double calcularArea() { return lado * lado; }
    void desenhar() { System.out.println("Desenhando um quadrado de lado " + lado); }
}

class Triangulo extends Forma {
    double base, altura;
    Triangulo(double base, double altura) { this.base = base; this.altura = altura; }
    double calcularArea() { return (base * altura) / 2; }
    void desenhar() { System.out.println("Desenhando um triângulo de base " + base + " e altura " + altura); }
}

public class Exercicio1 {
    public static void main(String[] args) {
        ArrayList<Forma> formas = new ArrayList<>();
        formas.add(new Circulo(5));
        formas.add(new Quadrado(4));
        formas.add(new Triangulo(3, 6));
        for (Forma f : formas) {
            f.desenhar();
            System.out.println("Área: " + f.calcularArea());
            System.out.println("------------------------");
        }
    }
}
