// 4. Cliente.java
public class Cliente {
    public static void main(String[] args) {
        
        //Chain of Responsibility é a melhor opção, porque o problema exige aplicar múltiplas regras de validação em cadeia. O padrão permite que a solicitação passe por uma sequência de objetos, garantindo validações condicionais e desacoplando o cliente da lógica. Ele é o mecanismo ideal para implementar o "Circuit Breaker" e o Rollback em validações sequenciais
        ValidadorBase validadorSchema = new ValidadorSchemaXML();
        ValidadorBase validadorCert = new ValidadorCertificadoDigital();
        ValidadorBase validadorFiscal = new ValidadorRegrasFiscais();
        ValidadorBase validadorBanco = new ValidadorBancoDados();
        ValidadorBase validadorSefaz = new ValidadorServicoSEFAZ();
        

        validadorSchema
            .setProximo(validadorCert)
            .setProximo(validadorFiscal)
            .setProximo(validadorBanco)  
            .setProximo(validadorSefaz);
        

        System.out.println("===== CASO 1: SUCESSO COMPLETO =====");
        DadosNF nfSucesso = new DadosNF("<nf>IMPOSTO_CALCULADO</nf>");
        validadorSchema.processar(nfSucesso);
        System.out.println("\nStatus Final NF Sucesso: " + nfSucesso.isValido());


        System.out.println("\n===== CASO 2: FALHA E ROLLBACK (Após Inserção) =====");

        DadosNF nfRollback = new DadosNF("<nf>IMPOSTO_CALCULADO</nf>"); 
        

        validadorSchema
            .setProximo(validadorCert)
            .setProximo(validadorBanco) 
            .setProximo(validadorSefaz);
        
        System.out.println("Status Inicial: " + validadorSchema.processar(nfRollback));
        


        System.out.println("\n===== CASO 3: CIRCUIT BREAKER (3 Falhas) =====");
        DadosNF nfBreaker = new DadosNF("CERT_EXPIRADO"); 
        

        ValidadorCertificadoDigital cert1 = new ValidadorCertificadoDigital();
        ValidadorCertificadoDigital cert2 = new ValidadorCertificadoDigital();
        ValidadorCertificadoDigital cert3 = new ValidadorCertificadoDigital();
        ValidadorCertificadoDigital cert4 = new ValidadorCertificadoDigital();
        
        cert1.setProximo(cert2).setProximo(cert3).setProximo(cert4);
        
        cert1.processar(nfBreaker);
        
        System.out.println("Contador de Falhas: " + nfBreaker.getContadorFalhas());
    }
}