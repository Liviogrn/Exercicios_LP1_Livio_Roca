package aula04.q01;

public class Produto {

    private String nome;
    private String cor;
    private int codigo;
    private double preco;
    private int estoque;
    private int tamanho_peso;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setTamanho_peso(int tamanho_peso) {
        this.tamanho_peso = tamanho_peso;
    }

    public int getTamanho_peso() {
        return tamanho_peso;
    }



}
