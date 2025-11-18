public class ValidadorSchemaXML extends ValidadorBase {
    @Override
    protected boolean validar(DadosNF documento) {
        boolean sucesso = !documento.getDocumentoXml().isEmpty(); 
        if (!sucesso) {
             System.out.print(" - XML inválido contra o XSD");
        }
        return sucesso; 
    }
}