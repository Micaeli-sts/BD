package model;

public class Contato {

    private String nome;
    private String numero;
    private String cidade;
    private String uf;

    public Contato(String nome, String numero, String cidade, String uf) {
        this.nome = nome;
        this.numero = numero;
        this.cidade = cidade;
        this.uf = uf;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }

    public String getCidade() {
        return cidade;
    }

    public String getUf() {
        return uf;
    }
}