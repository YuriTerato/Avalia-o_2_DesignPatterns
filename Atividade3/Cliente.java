public class Cliente {
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

        // O State foi escolhido para esse caso, pois o problema exige modelar um sistema com estados complexos de operação. O State possui comportamento dinamico por estado, possui controle de transicoes e flexibilidade de reescrita, em resumo o state e o mais legivel, e menos propenso a erros de logica.

        usina.ligar(); 

        System.out.println("\n--- Teste 1: Aumento de Temperatura ---");
        usina.verificarTemperatura(250.0);
        usina.verificarTemperatura(301.0); // OPERACAO_NORMAL -> ALERTA_AMARELO

        System.out.println("\n--- Teste 2: Modo Manutenção ---");
        usina.entrarEmManutencao();
        usina.verificarTemperatura(500.0); // Ignorado/Sobreescrito
        usina.desligar(); 


        System.out.println("\n--- Teste 3: Rota Crítica (Amarelo -> Vermelho -> Emergência) ---");
        usina.verificarTemperatura(450.0); 
        usina.verificarTemperatura(450.0);
        
        usina.acionarSistemaResfriamento(true); 
        

        System.out.println("\n--- Teste 4: Tentativa de Ação Ilegal ---");
        usina.entrarEmManutencao();
    }
}