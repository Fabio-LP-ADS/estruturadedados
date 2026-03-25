package lista;

import modelo.Produto;

public class Lista {

    private No inicio, auxiliar, atual;

    /**
     * Insere um novo produto ao final da lista (Complexidade O(1))
     */
    public void inserir(Produto produto) {
        if (inicio == null) {
            inicio = new No(produto, null);
            auxiliar = inicio;
        } else {
            atual = new No(produto, null);
            auxiliar.setProx(atual);
            auxiliar = atual;
        }
    }

    /**
     * Percorre a lista e imprime os produtos
     */
    public void exibir() {
        No e = inicio;
        while (e != null) {
            System.out.println(e.getProduto());
            e = e.getProx();
        }
    }

    /**
     * Busca um produto pelo seu ID
     */
    public Produto pesquisar(int id) {
        No e = inicio;
        while (e != null) {
            if (e.getProduto().getId() == id) {
                return e.getProduto();
            }
            e = e.getProx();
        }
        return null;
    }

    /**
     * Atualiza o preço de um produto se o ID for encontrado
     */
    public boolean atualizar(int id, float preco) {
        Produto p = pesquisar(id);
        if (p != null) {
            p.setPreco(preco);
            return true;
        }
        return false;
    }

    /**
     * Remove um produto da lista pelo ID
     */
    public boolean remover(int id) {
        No anterior = null;
        No e = inicio;

        while (e != null) {
            if (e.getProduto().getId() == id) {
                // Se o nó a ser removido for o primeiro
                if (e == inicio) {
                    inicio = e.getProx();
                } else {
                    // Liga o anterior ao próximo do atual, "pulando" o nó removido
                    anterior.setProx(e.getProx());
                }

                // Ajusta o ponteiro auxiliar caso o último elemento seja removido
                if (e == auxiliar) {
                    auxiliar = anterior;
                }

                return true;
            }
            anterior = e;
            e = e.getProx();
        }
        return false;
    }
}_