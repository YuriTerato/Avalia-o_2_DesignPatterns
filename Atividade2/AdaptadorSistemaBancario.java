import java.util.HashMap;


public class AdaptadorSistemaBancario implements ProcessadorTransacoes {
    

    private SistemaBancarioLegado sistemaLegado;
    private String statusRespostaLegado;

    public AdaptadorSistemaBancario(SistemaBancarioLegado legado) {
        this.sistemaLegado = legado;
        this.statusRespostaLegado = "NENHUMA";
    }
    

    private int traduzirMoeda(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0;
        }
    }

    @Override
    public boolean autorizar(String cartao, double valor, String moeda) {
        System.out.println("\n[ADAPTADOR] Convertendo requisição moderna para legado...");
        

        HashMap<String, Object> parametrosLegado = new HashMap<>();
        parametrosLegado.put("numeroCartao", cartao);
        parametrosLegado.put("valor", valor);
        

        parametrosLegado.put("codigoMoeda", traduzirMoeda(moeda));
        

        parametrosLegado.put("codigoAgencia", "9999-X"); 
        

        boolean sucesso = sistemaLegado.processarTransacao(parametrosLegado);
        

        if (sucesso) {
            this.statusRespostaLegado = "AUTORIZADA";
            return true;
        } else {
            this.statusRespostaLegado = "REJEITADA";
            return false;
        }
    }
    

    @Override
    public String obterStatusUltimaTransacao() {
        return "Status Retornado pelo Adaptador: " + this.statusRespostaLegado;
    }
}