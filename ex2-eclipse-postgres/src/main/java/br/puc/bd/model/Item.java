package br.puc.bd.model;

public class Item {
	private Integer id;
    private String nome;
    private String categoria;
    private String descricao;

    public Item() {}

    public Item(Integer id, String nome, String categoria, String descricao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public Item(String nome, String categoria, String descricao) {
        this(null, nome, categoria, descricao);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return "Item{id=" + id + ", nome='" + nome + "', categoria='" + categoria + "', descricao='" + descricao + "'}";
    }
}
