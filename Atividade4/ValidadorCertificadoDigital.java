public class ValidadorCertificadoDigital extends ValidadorBase {
    @Override
    protected boolean validar(DadosNF documento) {
        boolean certificadoValido = true;
        if (documento.getDocumentoXml().contains("CERT_EXPIRADO")) {
            certificadoValido = false;
            System.out.print(" - Certificado expirado ou revogado");
        }
        return certificadoValido;
    }
}