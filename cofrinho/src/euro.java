// Classe que representa a moeda europeia (Euro - EUR)
// Herda as características básicas da classe Moeda
public class Euro extends Moeda {
    
    // Constante com o valor de conversão do euro para o real brasileiro
    // Baseado em cotações de mercado, pode ser modificado quando necessário
    private static final double TAXA_CAMBIO = 5.50;
    
    // Construtor que define o valor inicial em euros
    public Euro(double quantia) {
        super(quantia);
    }
    
    // Implementação personalizada da conversão cambial
    // Calcula quanto vale esta quantia de euros em reais
    @Override
    public double paraReal() {
        return this.quantia * TAXA_CAMBIO;
    }
    
    // Método responsável por apresentar os dados desta moeda
    @Override
    public void mostrarDetalhes() {
        System.out.println("Euro (EUR): € " + String.format("%.2f", this.quantia));
    }
    
    // Conversão do objeto para formato de texto legível
    @Override
    public String toString() {
        return "Euro (EUR): € " + String.format("%.2f", this.quantia);
    }
}