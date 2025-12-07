import java.util.Scanner;

// Classe principal que contém o método main e o menu de interação
public class Principal {
    
    public static void main(String[] args) {
        // Cria o Scanner para ler entrada do usuário
        Scanner sc = new Scanner(System.in);
        
        // Cria uma instância do Cofrinho
        Cofrinho cofrinho = new Cofrinho();
        
        int opcao;
        
        // Loop principal do menu
        do {
            // Exibe o menu de opções
            System.out.println("\n===== COFRINHO DE MOEDAS =====");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Calcular Total em Real");
            System.out.println("0 - Sair");
            System.out.println("==============================");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();
            
            // Switch para tratar cada opção do menu
            switch (opcao) {
                case 1:
                    adicionarMoeda(sc, cofrinho);
                    break;
                case 2:
                    removerMoeda(sc, cofrinho);
                    break;
                case 3:
                    cofrinho.listagemMoedas();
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
    private static void adicionarMoeda(Scanner sc, Cofrinho cofrinho) {
        System.out.println("\n=== Adicionar Moeda ===");
        System.out.println("1 - Real");
        System.out.println("2 - Dólar");
        System.out.println("3 - Euro");
        System.out.print("Escolha o tipo de moeda: ");
        int tipoMoeda = sc.nextInt();
        
        System.out.print("Digite o valor da moeda: ");
        double valor = sc.nextDouble();
        
        // Usa polimorfismo: cria o objeto específico mas armazena como Moeda
        Moeda moeda = null;
        
        switch (tipoMoeda) {
            case 1:
                moeda = new Real(valor);
                break;
            case 2:
                moeda = new Dolar(valor);
                break;
            case 3:
                moeda = new Euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido!");
                return;
        }
        
        cofrinho.adicionar(moeda);
    }
    
    // Método auxiliar para remover moedas
    private static void removerMoeda(Scanner sc, Cofrinho cofrinho) {
        System.out.println("\n=== Remover Moeda ===");
        System.out.println("1 - Real");
        System.out.println("2 - Dólar");
        System.out.println("3 - Euro");
        System.out.print("Escolha o tipo de moeda: ");
        int tipoMoeda = sc.nextInt();
        
        System.out.print("Digite o valor da moeda: ");
        double valor = sc.nextDouble();
        
        // Cria uma moeda temporária para buscar e remover
        Moeda moeda = null;
        
        switch (tipoMoeda) {
            case 1:
                moeda = new Real(valor);
                break;
            case 2:
                moeda = new Dolar(valor);
                break;
            case 3:
                moeda = new Euro(valor);
                break;
            default:
                System.out.println("Tipo de moeda inválido!");
                return;
        }
        
        cofrinho.remover(moeda);
    }
}