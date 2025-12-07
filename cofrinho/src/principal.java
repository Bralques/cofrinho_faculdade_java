import java.util.Scanner;

// Classe principal que contém o método main e o menu de interação
public class principal {
    
    public static void main(String[] args) {
        // Cria o Scanner para ler entrada do usuário
        Scanner sc = new Scanner(System.in);
        
        // Cria uma instância do Cofrinho
        Cofrinho cofrinho = new Cofrinho();
        
        int opcao;
        
        // Loop principal do menu
        do {
            // Exibe o menu de opções
            System.out.println("\n===== COFRINHO DE Moedas =====");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Calcular Total em real");
            System.out.println("0 - Sair");
            System.out.println("==============================");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();
            
            // Switch para tratar cada opção do menu
            switch (opcao) {
                case 1:
                    adicionarmoeda(sc, cofrinho);
                    break;
                case 2:
                    removermoeda(sc, cofrinho);
                    break;
                case 3:
                    cofrinho.listagemmoedas();
                    break;
                case 4:
                    cofrinho.totalConvertido();
                    break;
                case 0:
                    System.out.println("\nEncerrando o programa... Até logo!");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
            
        } while (opcao != 0);
        
        // Fecha o Scanner
        sc.close();
    }
    
    // Método auxiliar para adicionar moedas
    private static void adicionarmoeda(Scanner sc, Cofrinho cofrinho) {
        System.out.println("\n=== Adicionar moeda ===");
        System.out.println("1 - real");
        System.out.println("2 - Dólar");
        System.out.println("3 - euro");
        System.out.print("Escolha o tipo de moeda: ");
        int tipomoeda = sc.nextInt();
        
        System.out.print("Digite o valor da moeda: ");
        double valor = sc.nextDouble();
        
        // Usa polimorfismo: cria o objeto específico mas armazena como moeda
        moeda moeda = null;
        
        switch (tipomoeda) {
            case 1:
                moeda = new real(valor);
                break;
            case 2:
                moeda = new dolar(valor);
                break;
            case 3:
                moeda = new euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido!");
                return;
        }
        
        cofrinho.adicionar(moeda);
    }
    
    // Método auxiliar para remover moedas
    private static void removermoeda(Scanner sc, Cofrinho cofrinho) {
        System.out.println("\n=== Remover moeda ===");
        System.out.println("1 - real");
        System.out.println("2 - Dólar");
        System.out.println("3 - euro");
        System.out.print("Escolha o tipo de moeda: ");
        int tipomoeda = sc.nextInt();
        
        System.out.print("Digite o valor da moeda: ");
        double valor = sc.nextDouble();
        
        // Cria uma moeda temporária para buscar e remover
        moeda moeda = null;
        
        switch (tipomoeda) {
            case 1:
                moeda = new real(valor);
                break;
            case 2:
                moeda = new dolar(valor);
                break;
            case 3:
                moeda = new euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido!");
                return;
        }
        
        cofrinho.remover(moeda);
    }
}