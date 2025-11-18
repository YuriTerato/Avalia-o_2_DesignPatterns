public class ContextoRiscoFinanceiro {

    private EstrategiaCalculoRisco estrategia;


    public ContextoRiscoFinanceiro(EstrategiaCalculoRisco estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }


    public void setEstrategia(EstrategiaCalculoRisco novaEstrategia) {
        this.estrategia = novaEstrategia;
        System.out.println("\n--- Estratégia de Risco Alterada com Sucesso ---");
    }


    public double executarCalculoRisco(ParametrosRisco parametros) {
        System.out.println("[Contexto] Iniciando cálculo de risco...");
        return estrategia.calcularRisco(parametros);
    }
}