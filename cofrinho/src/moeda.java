// Classe base abstrata que define o modelo para todas as moedas do sistema
// Esta classe não pode ser instanciada diretamente, apenas suas subclasses
public abstract class Moeda {
    // Atributo que armazena a quantia em dinheiro desta moeda
    // Protegido para permitir acesso direto pelas classes filhas
    protected double quantia;
    
    // Método construtor que inicializa o valor da moeda
    public Moeda(double quantia) {
        this.quantia = quantia;
    }
    
    // Método abstrato que força cada tipo de moeda a implementar sua própria conversão
    // Retorna o valor equivalente em moeda brasileira (Real)
    public abstract double paraReal();
    
    // Método abstrato que cada moeda usa para exibir suas informações específicas
    public abstract void mostrarDetalhes();
    
    // Métodos de acesso (getters e setters) para o atributo quantia
    public double getQuantia() {
        return quantia;
    }
    
    public void setQuantia(double quantia) {
        this.quantia = quantia;
    }
    
    // Sobrescrita do método equals para permitir comparação entre moedas
    // Duas moedas são consideradas iguais quando possuem mesmo tipo e mesmo valor
    @Override
    public boolean equals(Object objeto) {
        // Verifica se está comparando com ele mesmo
        if (this == objeto) return true;
        
        // Verifica se o objeto é nulo
        if (objeto == null) return false;
        
        // Verifica se são da mesma classe
        if (getClass() != objeto.getClass()) return false;
        
        // Faz o cast e compara os valores
        Moeda outraMoeda = (Moeda) objeto;
        return Double.compare(outraMoeda.quantia, quantia) == 0;
    }
}