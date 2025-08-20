package Formas;

public class Produto implements Exibivel {
    //1.Atributo String Nome double preco
    public String nome;
    public double preco;


    public Produto (String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
    }
}
