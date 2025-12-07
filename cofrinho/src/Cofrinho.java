import java.util.ArrayList;

// Classe que representa o cofrinho e gerencia a coleção de moedas
public class Cofrinho {
    
    // ArrayList para armazenar as moedas
    // Usa polimorfismo: guarda objetos do tipo Moeda (pode ser Real, Dolar ou Euro)
    private ArrayList<Moeda> listaMoedas;
    
    // Construtor que inicializa a lista vazia
    public Cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }
    
    // Método para adicionar uma moeda ao cofrinho
    public void adicionar(Moeda moeda) {
        this.listaMoedas.add(moeda);
        System.out.println("Moeda adicionada com sucesso!");
    }
    
    // Método para remover uma moeda específica do cofrinho
    public void remover(Moeda moeda) {
        // Usa o método equals para encontrar e remover a moeda
        if (this.listaMoedas.remove(moeda)) {
            System.out.println("Moeda removida com sucesso!");
        } else {
            System.out.println("Moeda não encontrada no cofrinho!");
        }
    }
    
    // Método para listar todas as moedas do cofrinho
    public void listagemMoedas() {
        if (this.listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        
        System.out.println("\n===== MOEDAS NO COFRINHO =====");
        // Percorre a lista e chama o método info() de cada moeda
        // Aqui acontece o polimorfismo: cada tipo de moeda exibe sua info de forma diferente
        for (Moeda moeda : this.listaMoedas) {
            moeda.info();
        }
        System.out.println("==============================\n");
    }
    
    // Método para calcular o valor total convertido para Real
    public void totalConvertido() {
        if (this.listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        
        double total = 0;
        
        // Percorre todas as moedas e soma os valores convertidos
        // Polimorfismo: cada moeda converte usando seu próprio método
        for (Moeda moeda : this.listaMoedas) {
            total += moeda.converterParaReal();
        }
        
        System.out.println("\n===== VALOR TOTAL =====");
        System.out.println("Total convertido em Real: R$ " + String.format("%.2f", total));
        System.out.println("=======================\n");
    }
}