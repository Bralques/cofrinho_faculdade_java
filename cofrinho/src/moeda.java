// Classe abstrata que serve como base para todos os tipos de moeda
public abstract class moeda {
    // Atributo protegido para que as classes filhas possam acessar
    protected double valor;
    
    // Construtor que recebe o valor da moeda
    public moeda(double valor) {
        this.valor = valor;
    }
    
    // Método abstrato que cada moeda específica deve implementar
    // Converte o valor da moeda para real (BRL)
    public abstract double converterParareal();
    
    // Método abstrato para exibir informações da moeda
    public abstract void info();
    
    // Getters e Setters
    public double getValor() {
        return valor;
    }
    
    public void setValor(double valor) {
        this.valor = valor;
    }
    
    // Método equals para comparar moedas (útil para remoção)
    // Duas moedas são iguais se têm o mesmo tipo e valor
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        
        moeda outra = (moeda) obj;
        return Double.compare(outra.valor, valor) == 0;
    }
}