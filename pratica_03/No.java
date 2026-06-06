package pratica_03;

public class No {
    int codigo;
    int altura;
    No esquerda, direita;

    public No(int codigo) {
        this.codigo = codigo;
        this.altura = 1; // Todo novo nó começa com altura 1
    }
}