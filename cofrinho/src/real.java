// Classe que representa a moeda brasileira (Real - BRL)
// Herda da classe abstrata Moeda
public class Real extends Moeda {
    
    // Construtor que recebe o valor e repassa para a classe mãe
    public Real(double quantia) {
        super(quantia);
    }
    
    // Implementação da conversão para Real
    // Como já é Real, simplesmente retorna o próprio valor sem conversão
    @Override
    public double paraReal() {
        return this.quantia;
    }
    
    // Implementação do método que mostra informações desta moeda
    @Override
    public void mostrarDetalhes() {
        System.out.println("Real (BRL): R$ " + String.format("%.2f", this.quantia));
    }
    
    // Método toString para representação textual do objeto
    @Override
    public String toString() {
        return "Real (BRL): R$ " + String.format("%.2f", this.quantia);
    }
}