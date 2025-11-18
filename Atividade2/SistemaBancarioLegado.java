import java.util.HashMap;


public class SistemaBancarioLegado {

    public boolean processarTransacao(HashMap<String, Object> parametros) {
        String cartao = (String) parametros.get("numeroCartao");
        Double valor = (Double) parametros.get("valor");
        Integer codigoMoeda = (Integer) parametros.get("codigoMoeda");
        String campoObrigatorioLegado = (String) parametros.get("codigoAgencia");
        System.out.println("\n[LEGADO] Recebendo transação...");
        
        if (codigoMoeda == null || codigoMoeda == 0) {
            System.out.println("[LEGADO] ERRO: Código de moeda é obrigatório.");
            return false;
        }
        
        if (campoObrigatorioLegado == null) {
            System.out.println("[LEGADO] ERRO: Campo obrigatório 'codigoAgencia' ausente.");
            return false;
        }

        System.out.printf("[LEGADO] Processando R$%.2f do cartão %s. Cód. Moeda: %d\n", valor, cartao, codigoMoeda);
        System.out.println("[LEGADO] Transação processada com sucesso. (Simulação)");
        
 
        return true; 
    }
}