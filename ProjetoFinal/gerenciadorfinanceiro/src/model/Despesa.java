
public abstract class Despesa {
    private int id;
    private String descricao;
    private double valor;
    private String dataRegistro;
    private PeriodicidadeTipo periodicidade;



    // CONSTRUTORES

    public Despesa() {
    }

    public Despesa(int id, String descricao, double valor, String dataRegistro, PeriodicidadeTipo periodicidade) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.dataRegistro = dataRegistro;
        this.periodicidade = periodicidade;
    }

    // GETTERS E SETTERS
    public void setId(int id) {this.id = id;}
    public int getId() {return id;}

    public void setDescricao(String descricao) {this.descricao = descricao;}
    public String getDescricao() {return descricao;}

    public void setValor(double valor) {this.valor = valor;}
    public double getValor() {return valor;}

    public void setDataRegistro(String dataRegistro) {this.dataRegistro = dataRegistro;}
    public String getDataRegistro() {return dataRegistro;}

    public void setPeriodicidade(PeriodicidadeTipo periodicidade) {this.periodicidade = periodicidade;}
    public PeriodicidadeTipo getPeriodicidade() {return periodicidade;}

    // MÉTODOS

    public abstract double getValorMensalizado();

    // toString
    @Override
    public String toString() {
        return "Despesa{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", valor=" + valor +
                ", dataRegistro='" + dataRegistro + '\'' +
                ", periodicidade=" + periodicidade +
                '}';
    }
    
}
