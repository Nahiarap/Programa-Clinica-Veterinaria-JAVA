package clinica;

public abstract class Animal {
    private final int codigo;
    private String nome;
    private int idade;
    private double peso;

    private static int proximoCodigo = 1;

    public Animal(String nome, int idade, double peso) {
        this.codigo = proximoCodigo++;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
               "\nNome: " + nome +
               "\nIdade: " + idade + " anos" +
               "\nPeso: " + String.format("%.2f", peso) + " kg";
    }
}
