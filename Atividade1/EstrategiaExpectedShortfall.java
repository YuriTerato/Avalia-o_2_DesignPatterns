public class EstrategiaExpectedShortfall implements EstrategiaCalculoRisco {
    @Override
    public double calcularRisco(ParametrosRisco parametros) {
        System.out.println("-> Executando Algoritmo: Expected Shortfall (ES)");
        System.out.println("   Contexto: Foco na perda média esperada além do VaR.");
        return parametros.getValorPortifolio() * 0.07;
    }
}