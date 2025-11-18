public class ParametrosRisco {
    private double valorPortifolio;
    private double nivelConfianca;
    private String cenarioEstresse; 

    public ParametrosRisco(double valorPortifolio, double nivelConfianca, String cenarioEstresse) {
        this.valorPortifolio = valorPortifolio;
        this.nivelConfianca = nivelConfianca;
        this.cenarioEstresse = cenarioEstresse;
    }


    public double getValorPortifolio() { return valorPortifolio; }
    public double getNivelConfianca() { return nivelConfianca; }
    public String getCenarioEstresse() { return cenarioEstresse; }
}