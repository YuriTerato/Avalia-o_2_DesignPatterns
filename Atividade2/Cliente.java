public class Cliente {
    public static void main(String[] args) {

        //A ideia para a utilização do adapter, é porque estamos integrando um legado bancário que possui uma interface complexa e nao compativel, o requisito principal e converter a interface moderna para a assinatura do legado. O adapter resolve, funcionando como um "tradutor" 
        SistemaBancarioLegado legado = new SistemaBancarioLegado();

        ProcessadorTransacoes processador = new AdaptadorSistemaBancario(legado);


        System.out.println("--- 1. Transação em BRL (OK) ---");

        processador.autorizar("4002892292104545", 500.0, "BRL");
        

        System.out.println("[CLIENTE] Status: " + processador.obterStatusUltimaTransacao());


        System.out.println("\n--- 2. Transação Invalida (Moeda Inexistente no Legado) ---");
        processador.autorizar("1234123412341234", 100.0, "JPY");
        System.out.println("[CLIENTE] Status: " + processador.obterStatusUltimaTransacao());
    }
}