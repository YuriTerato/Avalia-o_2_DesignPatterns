public abstract class ValidadorBase {
    private ValidadorBase proximoValidador;
    private final int TIMEOUT_SEGUNDOS = 5; 


    public ValidadorBase setProximo(ValidadorBase proximo) {
        this.proximoValidador = proximo;
        return proximo;
    }


    public boolean processar(DadosNF documento) {
        

        if (documento.getContadorFalhas() >= 3) {
            System.out.println("\n*** CIRCUIT BREAKER ATIVADO *** (3 falhas ou mais). Cadeia interrompida.");
            if (!documento.isValido()) {
                documento.executarRollback();
            }
            return false;
        }

        System.out.print("\n[INÍCIO] " + this.getClass().getSimpleName() + "...");

        try {
            simularProcessamentoComTimeout(); 
            
            if (validar(documento)) {
                System.out.println(" [SUCESSO]");
                if (proximoValidador != null) {
                    return proximoValidador.processar(documento);
                }
                return true;
            } else {
                System.out.println(" [FALHA]");
                documento.registrarFalha();
                return false;
            }
        } catch (RuntimeException e) {
            System.out.println(" [ERRO: Timeout ou Execução]");
            documento.registrarFalha();
            return false;
        }
    }

    private void simularProcessamentoComTimeout() {
        try {
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            throw new RuntimeException("Timeout excedido na simulação.");
        }
    }

    protected abstract boolean validar(DadosNF documento);
}