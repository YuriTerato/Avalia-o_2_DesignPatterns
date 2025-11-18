public class ValidadorServicoSEFAZ extends ValidadorBase {
    @Override
    protected boolean validar(DadosNF documento) {
        if (documento.getDocumentoXml().contains("REJEITADO_SEFAZ")) {
             System.out.print(" - Serviço SEFAZ rejeitou o documento");
             return false;
        }
        return true; 
    }
}