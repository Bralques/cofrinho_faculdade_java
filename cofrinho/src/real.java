// Classe que representa moedas em Real (BRL)
public class Real extends Moeda {
    
    // Construtor que chama o construtor da classe pai
    public Real(double valor) {
        super(valor);
    }
    
    // Implementação do método de conversão
    // Como já está em Real, apenas retorna o próprio valor
    @Override
    public double converterParaReal() {
        return this.valor;
    }
    
    // Implementação do método info para exibir dados da moeda
    @Override
    public void info() {
        System.out.println("Real: R$ " + String.format("%.2f", this.valor));
    }
    
    // Sobrescrita do toString para facilitar exibição
    @Override
    public String toString() {
        return "Real: R$ " + String.format("%.2f", this.valor);
    }
}