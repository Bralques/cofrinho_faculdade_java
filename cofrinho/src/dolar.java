// Classe que representa moedas em Dólar (USD)
public class Dolar extends Moeda {
    
    // Taxa de conversão de Dólar para Real
    // Você pode ajustar este valor conforme necessário
    private static final double COTACAO = 5.00;
    
    // Construtor que chama o construtor da classe pai
    public Dolar(double valor) {
        super(valor);
    }
    
    // Implementação do método de conversão
    // Multiplica o valor em dólar pela cotação
    @Override
    public double converterParaReal() {
        return this.valor * COTACAO;
    }
    
    // Implementação do método info para exibir dados da moeda
    @Override
    public void info() {
        System.out.println("Dólar: US$ " + String.format("%.2f", this.valor));
    }
    
    // Sobrescrita do toString para facilitar exibição
    @Override
    public String toString() {
        return "Dólar: US$ " + String.format("%.2f", this.valor);
    }
}