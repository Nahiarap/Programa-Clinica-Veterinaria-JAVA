package clinica;

public class Gato extends AnimalDomestico {
    private String tipoPelagem; // curta, média, longa
    private boolean castrado;
    private String temperamento; // calmo, agressivo

    public Gato(String nome, int idade, double peso, String nomeTutor, String raca, 
                String tipoPelagem, boolean castrado, String temperamento) {
        super(nome, idade, peso, nomeTutor, raca);
        this.tipoPelagem = tipoPelagem;
        this.castrado = castrado;
        this.temperamento = temperamento;
    }

    public String getTipoPelagem() {
        return tipoPelagem;
    }

    public void setTipoPelagem(String tipoPelagem) {
        this.tipoPelagem = tipoPelagem;
    }

    public boolean isCastrado() {
        return castrado;
    }

    public void setCastrado(boolean castrado) {
        this.castrado = castrado;
    }

    public String getTemperamento() {
        return temperamento;
    }

    public void setTemperamento(String temperamento) {
        this.temperamento = temperamento;
    }

    @Override
    public double calcularTaxaBanho() {
        double taxaBase = 30.0;
        if (tipoPelagem.equalsIgnoreCase("média") || tipoPelagem.equalsIgnoreCase("media")) {
            return taxaBase + 15.0;
        } else if (tipoPelagem.equalsIgnoreCase("longa")) {
            return taxaBase + 30.0;
        } else {
            // "curta" ou outros sem acréscimo
            return taxaBase;
        }
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nPelagem: " + tipoPelagem +
               "\nCastrado: " + (castrado ? "Castrado" : "Não castrado") +
               "\nTemperamento: " + temperamento +
               "\nTaxa de Banho: R$ " + String.format("%.2f", calcularTaxaBanho());
    }
}
