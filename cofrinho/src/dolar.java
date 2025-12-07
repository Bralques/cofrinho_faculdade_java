// Classe que representa a moeda americana (Dólar - USD)
// Estende a classe base Moeda
public class Dolar extends Moeda {
    
    // Constante que define a taxa de câmbio do dólar para real
    // Este valor pode ser ajustado conforme a cotação atual do mercado
    private static final double TAXA_CAMBIO = 5.00;
    
    // Construtor que inicializa o valor em dólares
    public Dolar(double quantia) {
        super(quantia);
    }
    
    // Implementação do método de conversão para moeda brasileira
    // Multiplica o valor em dólar pela taxa de câmbio atual
    @Override
    public double paraReal() {
        return this.quantia * TAXA_CAMBIO;
    }
    
    // Método que exibe as informações desta moeda no console
    @Override
    public void mostrarDetalhes() {
        System.out.println("Dólar (USD): US$ " + String.format("%.2f", this.quantia));
    }
    
    // Representação em texto desta moeda
    @Override
    public String toString() {
        return "Dólar (USD): US$ " + String.format("%.2f", this.quantia);
    }
}