package model.Renda;
    
public class Bonus extends Renda {
    private String motivo;


    // CONSTRUTORES

    public Bonus(){
        super();
    }
    
    public Bonus(int id, String descricao, double valor, String motivo) {
        super(id, descricao, valor);
        this.motivo = motivo;
    }


    // GETTERS E SETTERS

    public void setMotivo(String motivo) {this.motivo = motivo;}
    public String getMotivo() {return motivo;}

    // MÉTODOS

    @Override
    public double getValorEfetivo() {
        return getValor();
    }   

    // toString
    @Override
    public String toString() {
        return "Bonus{" +
                "id=" + getId() +
                ", descricao='" + getDescricao() + '\'' +
                ", valor=" + getValor() +
                ", motivo='" + motivo + '\'' +
                '}';
    }
}
