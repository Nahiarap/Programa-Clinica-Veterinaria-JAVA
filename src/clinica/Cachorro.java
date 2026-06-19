package clinica;

public class Cachorro extends AnimalDomestico {
    private String porte; // pequeno, médio, grande
    private boolean vacinadoContraRaiva;
    private boolean adestrado;

    public Cachorro(String nome, int idade, double peso, String nomeTutor, String raca, 
                    String porte, boolean vacinadoContraRaiva, boolean adestrado) {
        super(nome, idade, peso, nomeTutor, raca);
        this.porte = porte;
        this.vacinadoContraRaiva = vacinadoContraRaiva;
        this.adestrado = adestrado;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public boolean isVacinadoContraRaiva() {
        return vacinadoContraRaiva;
    }

    public void setVacinadoContraRaiva(boolean vacinadoContraRaiva) {
        this.vacinadoContraRaiva = vacinadoContraRaiva;
    }

    public boolean isAdestrado() {
        return adestrado;
    }

    public void setAdestrado(boolean adestrado) {
        this.adestrado = adestrado;
    }

    @Override
    public double calcularTaxaBanho() {
        double taxaBase = 50.0;
        if (porte.equalsIgnoreCase("médio") || porte.equalsIgnoreCase("medio")) {
            return taxaBase + 20.0;
        } else if (porte.equalsIgnoreCase("grande")) {
            return taxaBase + 40.0;
        } else {
            // "pequeno" ou outros sem acréscimo
            return taxaBase;
        }
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nPorte: " + porte +
               "\nVacina contra raiva: " + (vacinadoContraRaiva ? "Vacinado" : "Não vacinado") +
               "\nSituação de adestramento: " + (adestrado ? "Adestrado" : "Não adestrado") +
               "\nTaxa de Banho: R$ " + String.format("%.2f", calcularTaxaBanho());
    }
}
