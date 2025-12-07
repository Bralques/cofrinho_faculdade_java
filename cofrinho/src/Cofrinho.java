import java.util.ArrayList;

// Classe responsável por gerenciar todas as operações do cofrinho virtual
// Mantém e manipula uma coleção de diferentes tipos de moedas
public class Cofrinho {
    
    // Estrutura de dados que armazena todas as moedas guardadas no cofrinho
    // Utilizamos ArrayList por sua flexibilidade e facilidade de uso
    // O polimorfismo permite armazenar Real, Dolar e Euro na mesma lista
    private ArrayList<Moeda> moedasGuardadas;
    
    // Construtor que prepara o cofrinho vazio para receber moedas
    public Cofrinho() {
        this.moedasGuardadas = new ArrayList<>();
    }
    
    // Método que insere uma nova moeda na coleção do cofrinho
    public void guardarMoeda(Moeda moeda) {
        this.moedasGuardadas.add(moeda);
        System.out.println("✓ Moeda guardada no cofrinho!");
    }
    
    // Método que procura e retira uma moeda específica da coleção
    // Utiliza o método equals da classe Moeda para encontrar a moeda correta
    public void retirarMoeda(Moeda moeda) {
        boolean removido = this.moedasGuardadas.remove(moeda);
        
        if (removido) {
            System.out.println("✓ Moeda retirada do cofrinho!");
        } else {
            System.out.println("✗ Esta moeda não foi encontrada no cofrinho!");
        }
    }
    
    // Método que apresenta todas as moedas atualmente no cofrinho
    public void exibirMoedas() {
        // Verifica se há moedas para mostrar
        if (this.moedasGuardadas.isEmpty()) {
            System.out.println("\n⚠ Seu cofrinho está vazio no momento!");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║   MOEDAS NO SEU COFRINHO       ║");
        System.out.println("╚════════════════════════════════╝");
        
        // Percorre a lista e chama o método mostrarDetalhes de cada moeda
        // Aqui vemos o polimorfismo em ação: cada tipo de moeda se apresenta de forma única
        for (Moeda m : this.moedasGuardadas) {
            m.mostrarDetalhes();
        }
        System.out.println();
    }
    
    // Método que calcula quanto dinheiro há no total, tudo convertido para Real
    public void calcularValorTotal() {
        // Verifica se existe alguma moeda para calcular
        if (this.moedasGuardadas.isEmpty()) {
            System.out.println("\n⚠ Não há moedas para calcular!");
            return;
        }
        
        double valorTotalEmReais = 0.0;
        
        // Soma o valor de todas as moedas após converter para Real
        // Polimorfismo: cada moeda usa seu próprio método de conversão
        for (Moeda m : this.moedasGuardadas) {
            valorTotalEmReais += m.paraReal();
        }
        
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║      VALOR TOTAL GUARDADO      ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.printf("║  Total em Real: R$ %-11.2f ║\n", valorTotalEmReais);
        System.out.println("╚════════════════════════════════╝\n");
    }
}