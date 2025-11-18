public class EstrategiaStressTesting implements EstrategiaCalculoRisco {
    @Override
    public double calcularRisco(ParametrosRisco parametros) {
        System.out.println("-> Executando Algoritmo: Stress Testing");
        System.out.println("   Contexto: Simulação de cenário de estresse: " + parametros.getCenarioEstresse());
        return parametros.getValorPortifolio() * 0.15;
    }
}