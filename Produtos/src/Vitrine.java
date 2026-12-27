public static void main(String[] args) {
    ArrayList<Produto> listaProdutos = new ArrayList<>();

    Produto produto1 = new Produto("Mochila", 30.30, 5);
    Produto produto2 = new Produto("Faca", 10.50, 8);

    listaProdutos.add(produto1);
    listaProdutos.add(produto2);

    System.out.println("Tamanho da lista: " + listaProdutos.size());
    System.out.println("Produto na posição 0: " + listaProdutos.get(0).getNome());

    ProdutoPerecivel produtoPerecivel = new ProdutoPerecivel("Arroz", 11.99, 2, "20-08-2027");
    System.out.println(produtoPerecivel);

}