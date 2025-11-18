public class ValidadorRegrasFiscais extends ValidadorBase {
    @Override
    protected boolean validar(DadosNF documento) {
        boolean sucesso = documento.getDocumentoXml().contains("IMPOSTO_CALCULADO");
        if (!sucesso) {
            System.out.print(" - Cálculo de impostos incorreto");
        }
        return sucesso;
    }
}