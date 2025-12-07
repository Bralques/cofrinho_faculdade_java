import java.util.ArrayList;

// Classe que representa o cofrinho e gerencia a coleção de moedas
public class Cofrinho {
    
    // ArrayList para armazenar as moedas
    // Usa polimorfismo: guarda objetos do tipo moeda (pode ser real, dolar ou euro)
    private ArrayList<moeda> listamoedas;
    
    // Construtor que inicializa a lista vazia
    public Cofrinho() {
        this.listamoedas = new ArrayList<>();
    }
    
    // Método para adicionar uma moeda ao cofrinho
    public void adicionar(moeda moeda) {
        this.listamoedas.add(moeda);
        System.out.println("moeda adicionada com sucesso!");
    }
    
    // Método para remover uma moeda específica do cofrinho
    public void remover(moeda moeda) {
        // Usa o método equals para encontrar e remover a moeda
        if (this.listamoedas.remove(moeda)) {
            System.out.println("moeda removida com sucesso!");
        } else {
            System.out.println("moeda não encontrada no cofrinho!");
        }
    }
    
    // Método para listar todas as moedas do cofrinho
    public void listagemmoedas() {
        if (this.listamoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        
        System.out.println("\n===== moedaS NO COFRINHO =====");
        // Percorre a lista e chama o método info() de cada moeda
        // Aqui acontece o polimorfismo: cada tipo de moeda exibe sua info de forma diferente
        for (moeda moeda : this.listamoedas) {
            moeda.info();
        }
        System.out.println("==============================\n");
    }
    
    // Método para calcular o valor total convertido para real
    public void totalConvertido() {
        if (this.listamoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        
        double total = 0;
        
        // Percorre todas as moedas e soma os valores convertidos
        // Polimorfismo: cada moeda converte usando seu próprio método
        for (moeda moeda : this.listamoedas) {
            total += moeda.converterParareal();
        }
        
        System.out.println("\n===== VALOR TOTAL =====");
        System.out.println("Total convertido em real: R$ " + String.format("%.2f", total));
        System.out.println("=======================\n");
    }
}