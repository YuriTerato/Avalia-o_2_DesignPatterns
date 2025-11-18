import java.util.ArrayList;
import java.util.List;

public class DadosNF {
    private String documentoXml;
    private boolean valido = true;
    private int contadorFalhas = 0;
    
    private List<String> registroModificacoes = new ArrayList<>(); 

    public DadosNF(String xml) {
        this.documentoXml = xml;
    }

    public String getDocumentoXml() { return documentoXml; }
    public boolean isValido() { return valido; }
    public int getContadorFalhas() { return contadorFalhas; }

    public void registrarFalha() {
        this.contadorFalhas++;
        this.valido = false;
        System.out.println("### Falha Registrada. Total: " + this.contadorFalhas + " ###");
    }

    public void registrarModificacao(String acao) {
        this.registroModificacoes.add(acao);
    }
    
    public void executarRollback() {
        if (!registroModificacoes.isEmpty()) {
            System.out.println("--- ROLLBACK INICIADO ---");
            for (String acao : registroModificacoes) {
                System.out.println("  Desfazendo: " + acao.replace("INSERÇÃO", "REMOÇÃO/DELETE"));
            }
            registroModificacoes.clear();
            System.out.println("--- ROLLBACK CONCLUÍDO ---");
        }
    }
}