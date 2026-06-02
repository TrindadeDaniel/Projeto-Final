package model.Renda;

public class Desconto extends Renda {
    private String motivo;

    // CONSTRUTORES
    
    public Desconto() {
        super();
    }

    public Desconto(int id, String descricao, double valor, String motivo) {
        super(id, descricao, valor);
        this.motivo = motivo;
    }

    // GETTERS E SETTERS

    public void setMotivo(String motivo) {this.motivo = motivo;}
    public String getMotivo() {return motivo;}


    // MÉTODOS

    @Override
    public double getValorEfetivo() {
        return -getValor();
    }

    // toString

    @Override
    public String toString() {
        return "Desconto{" +
                "id=" + getId() +
                ", descricao='" + getDescricao() + '\'' +
                ", valor=" + getValor() +
                ", motivo='" + motivo + '\'' +
                '}';
    }
    
}
