// Classe que representa moedas em real (BRL)
public class real extends moeda {
    
    // Construtor que chama o construtor da classe pai
    public real(double valor) {
        super(valor);
    }
    
    // Implementação do método de conversão
    // Como já está em real, apenas retorna o próprio valor
    @Override
    public double converterParareal() {
        return this.valor;
    }
    
    // Implementação do método info para exibir dados da moeda
    @Override
    public void info() {
        System.out.println("real: R$ " + String.format("%.2f", this.valor));
    }
    
    // Sobrescrita do toString para facilitar exibição
    @Override
    public String toString() {
        return "real: R$ " + String.format("%.2f", this.valor);
    }
}