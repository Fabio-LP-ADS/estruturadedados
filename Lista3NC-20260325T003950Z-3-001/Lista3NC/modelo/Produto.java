package modelo;

public class Produto {
    private String nome;
    private float preco;
    private int id;
    private static int cont=1;

    public Produto() {
        this.id=cont++;
    }

    public Produto(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
        this.id = cont++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Produto{" + "nome=" + nome + ", preco="
                + preco + ", id=" + id + '}';
    }


}
