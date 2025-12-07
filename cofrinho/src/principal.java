import java.util.Scanner;

// Classe principal que inicia o programa e controla o fluxo de interação com o usuário
// Aqui fica o menu e todas as chamadas para as funcionalidades do cofrinho
public class Principal {
    
    public static void main(String[] args) {
        // Scanner para capturar as entradas do usuário via teclado
        Scanner entrada = new Scanner(System.in);
        
        // Instancia o objeto cofrinho que vai gerenciar as moedas
        Cofrinho meuCofrinho = new Cofrinho();
        
        int opcaoEscolhida;
        
        // Loop principal que mantém o programa rodando até o usuário decidir sair
        do {
            // Apresentação do menu principal com todas as opções disponíveis
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║     COFRINHO VIRTUAL - MENU        ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║  1 → Guardar moeda no cofrinho     ║");
            System.out.println("║  2 → Retirar moeda do cofrinho     ║");
            System.out.println("║  3 → Ver todas as moedas           ║");
            System.out.println("║  4 → Calcular valor total (R$)     ║");
            System.out.println("║  0 → Sair do programa              ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Digite sua escolha: ");
            
            opcaoEscolhida = entrada.nextInt();
            
            // Estrutura de decisão que direciona para cada funcionalidade
            switch (opcaoEscolhida) {
                case 1:
                    // Chama o método para adicionar moeda
                    inserirNovaMoeda(entrada, meuCofrinho);
                    break;
                    
                case 2:
                    // Chama o método para remover moeda
                    excluirMoeda(entrada, meuCofrinho);
                    break;
                    
                case 3:
                    // Mostra todas as moedas guardadas
                    meuCofrinho.exibirMoedas();
                    break;
                    
                case 4:
                    // Calcula e mostra o valor total
                    meuCofrinho.calcularValorTotal();
                    break;
                    
                case 0:
                    // Mensagem de despedida ao encerrar
                    System.out.println("\n╔════════════════════════════════════╗");
                    System.out.println("║  Obrigado por usar o Cofrinho!     ║");
                    System.out.println("║  Volte sempre! 💰                  ║");
                    System.out.println("╚════════════════════════════════════╝\n");
                    break;
                    
                default:
                    // Tratamento para opções inválidas
                    System.out.println("\n⚠ Opção inválida! Por favor, escolha uma opção entre 0 e 4.");
            }
            
        } while (opcaoEscolhida != 0);
        
        // Libera os recursos do Scanner ao finalizar
        entrada.close();
    }
    
    // Método auxiliar que gerencia o processo de adicionar uma nova moeda
    private static void inserirNovaMoeda(Scanner entrada, Cofrinho cofrinho) {
        System.out.println("\n--- Adicionar Nova Moeda ---");
        System.out.println("Tipos disponíveis:");
        System.out.println("  [1] Real (BRL)");
        System.out.println("  [2] Dólar (USD)");
        System.out.println("  [3] Euro (EUR)");
        System.out.print("Qual tipo de moeda? ");
        int tipoMoeda = entrada.nextInt();
        
        System.out.print("Digite o valor: ");
        double valorMoeda = entrada.nextDouble();
        
        // Variável que vai receber o objeto moeda criado
        // Usa polimorfismo: pode apontar para Real, Dolar ou Euro
        Moeda novaMoeda = null;
        
        // Cria o objeto correto baseado na escolha do usuário
        switch (tipoMoeda) {
            case 1:
                novaMoeda = new Real(valorMoeda);
                break;
            case 2:
                novaMoeda = new Dolar(valorMoeda);
                break;
            case 3:
                novaMoeda = new Euro(valorMoeda);
                break;
            default:
                System.out.println("✗ Tipo de moeda inválido!");
                return; // Sai do método sem adicionar nada
        }
        
        // Adiciona a moeda criada no cofrinho
        cofrinho.guardarMoeda(novaMoeda);
    }
    
    // Método auxiliar que trata a remoção de moedas do cofrinho
    private static void excluirMoeda(Scanner entrada, Cofrinho cofrinho) {
        System.out.println("\n--- Retirar Moeda ---");
        System.out.println("Qual moeda deseja retirar?");
        System.out.println("  [1] Real (BRL)");
        System.out.println("  [2] Dólar (USD)");
        System.out.println("  [3] Euro (EUR)");
        System.out.print("Tipo: ");
        int tipoMoeda = entrada.nextInt();
        
        System.out.print("Valor exato da moeda: ");
        double valorMoeda = entrada.nextDouble();
        
        // Cria uma moeda temporária para buscar e remover
        Moeda moedaParaRemover = null;
        
        switch (tipoMoeda) {
            case 1:
                moedaParaRemover = new Real(valorMoeda);
                break;
            case 2:
                moedaParaRemover = new Dolar(valorMoeda);
                break;
            case 3:
                moedaParaRemover = new Euro(valorMoeda);
                break;
            default:
                System.out.println("✗ Tipo de moeda inválido!");
                return;
        }
        
        // Tenta remover a moeda do cofrinho
        cofrinho.retirarMoeda(moedaParaRemover);
    }
}