package model.Renda;

public class SalarioFixo extends Renda {

    private int mesReferencia;
    private int anoReferencia;


    // CONSTRUTORES

    public SalarioFixo() {
        super();
    }

    public SalarioFixo(int id, String descricao, double valor, int mesReferencia, int anoReferencia) {
        super(id, descricao, valor);
        this.mesReferencia = mesReferencia;
        this.anoReferencia = anoReferencia;
    }

    // GETTERS E SETTERS

    public void setMesReferencia(int mesReferencia) {this.mesReferencia = mesReferencia;}
    public int getMesReferencia() {return mesReferencia;}

    public void setAnoReferencia(int anoReferencia) {this.anoReferencia = anoReferencia;}
    public int getAnoReferencia() {return anoReferencia;}

    // MÉTODOS

    @Override
    public double getValorEfetivo() {
        return getValor();
    }

    //toString

    @Override
    public String toString() {
        return "SalarioFixo{" +
                "id=" + getId() +
                ", descricao='" + getDescricao() + '\'' +
                ", valor=" + getValor() +
                ", mesReferencia=" + mesReferencia +
                ", anoReferencia=" + anoReferencia +
                '}';
    }
}
