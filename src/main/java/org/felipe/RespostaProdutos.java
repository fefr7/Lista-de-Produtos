package org.felipe;

import java.util.List;

public class RespostaProdutos {
    private List<Produto> products;
    private int total;
    private int skip;
    private int limit;

    public RespostaProdutos() {}

    public List<Produto> getProducts() {
        return products;
    }

    public int getTotal() {
        return total;
    }

    public int getSkip() {
        return skip;
    }

    public int getLimit() {
        return limit;
    }
}