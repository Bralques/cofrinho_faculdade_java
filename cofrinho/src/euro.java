// Classe que representa moedas em euro (EUR)
public class euro extends moeda {
    
    // Taxa de conversão de euro para real
    // Você pode ajustar este valor conforme necessário
    private static final double COTACAO = 5.50;
    
    // Construtor que chama o construtor da classe pai
    public euro(double valor) {
        super(valor);
    }
    
    // Implementação do método de conversão
    // Multiplica o valor em euro pela cotação
    @Override
    public double converterParareal() {
        return this.valor * COTACAO;
    }
    
    // Implementação do método info para exibir dados da moeda
    @Override
    public void info() {
        System.out.println("euro: € " + String.format("%.2f", this.valor));
    }
    
    // Sobrescrita do toString para facilitar exibição
    @Override
    public String toString() {
        return "euro: € " + String.format("%.2f", this.valor);
    }
}