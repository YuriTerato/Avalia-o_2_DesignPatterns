public class DemoRisco {
    public static void main(String[] args) {

        //A ideia de usar o Strategy é por conta dos algoritmos intercambiáveis em tempo de execuão, o requisito é mudar dinamicamente, e o strategy cumpre, desacoplamento e encapsulamento do contexto completo ParametrosRiscopermite que os algoritmos compartilher um contexto com múltiplos parametros//


        ParametrosRisco parametros = new ParametrosRisco(1000000.0, 0.99, "Queda de 30% no mercado");
        
        ContextoRiscoFinanceiro contexto = new ContextoRiscoFinanceiro(new EstrategiaVaR());
        double resultadoVaR = contexto.executarCalculoRisco(parametros);
        System.out.printf("   Resultado Final (VaR): R$%.2f\n", resultadoVaR);


        contexto.setEstrategia(new EstrategiaExpectedShortfall());
        double resultadoES = contexto.executarCalculoRisco(parametros);
        System.out.printf("   Resultado Final (ES): R$%.2f\n", resultadoES);

     
        contexto.setEstrategia(new EstrategiaStressTesting());
        double resultadoStress = contexto.executarCalculoRisco(parametros);
        System.out.printf("   Resultado Final (Stress): R$%.2f\n", resultadoStress);
    }
}