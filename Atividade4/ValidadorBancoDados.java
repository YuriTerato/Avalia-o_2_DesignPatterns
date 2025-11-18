public class ValidadorBancoDados extends ValidadorBase {
    @Override
    protected boolean validar(DadosNF documento) {
        if (!documento.getDocumentoXml().contains("DUPLICADO")) {
            documento.registrarModificacao("INSERÇÃO no Banco de Dados (NF: " + documento.getDocumentoXml() + ")");
            return true;
        } else {
             System.out.print(" - Duplicidade de número da NF encontrada");
             return false;
        }
    }
}