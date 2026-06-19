package clinica;

public abstract class AnimalDomestico extends Animal {
    private String nomeTutor;
    private String raca;

    public AnimalDomestico(String nome, int idade, double peso, String nomeTutor, String raca) {
        super(nome, idade, peso);
        this.nomeTutor = nomeTutor;
        this.raca = raca;
    }

    public String getNomeTutor() {
        return nomeTutor;
    }

    public void setNomeTutor(String nomeTutor) {
        this.nomeTutor = nomeTutor;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    // Abstract method to force specific animal types to calculate bath fees
    public abstract double calcularTaxaBanho();

    @Override
    public String toString() {
        return super.toString() +
               "\nTutor: " + nomeTutor +
               "\nRaça: " + raca;
    }
}
