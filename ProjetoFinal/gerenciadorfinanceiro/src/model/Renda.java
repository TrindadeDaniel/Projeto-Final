package model;

public abstract class Renda {
    private String descricao;
    private double valor;
    private String data;
    private int id;
    

    // CONSTRUTORES

    public  Renda() {
    }


    public Renda(String descricao, double valor, String data, int id) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.id = id;
    }

    // GETTERS E SETTERS

    public void setDescricao(String descricao) {this.descricao = descricao;}
    public String getDescricao() {return descricao;}

    public void setValor(double valor) {this.valor = valor;}
    public double getValor() {return valor;}

    public void setData(String data) {this.data = data;}
    public String getData() {return data;}

    public void setId(int id) {this.id = id;}
    public int getId() {return id;}


    // MÉTODOS

    public abstract double getValorEfetivo();


    // toString

    @Override
    public String toString() {
        return "Renda{" +
                "descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", data='" + data + '\'' +
                ", id=" + id +
                '}';
    }



}
