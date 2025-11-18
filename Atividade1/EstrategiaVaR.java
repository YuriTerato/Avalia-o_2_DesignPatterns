public class EstrategiaVaR implements EstrategiaCalculoRisco {
    @Override
    public double calcularRisco(ParametrosRisco parametros) {
        System.out.println("-> Executando Algoritmo: Value at Risk (VaR)");
        System.out.println("   Contexto: Analisando R$" + parametros.getValorPortifolio() + " com nível de confiança " + parametros.getNivelConfianca());
        return parametros.getValorPortifolio() * 0.05; 
    }
}