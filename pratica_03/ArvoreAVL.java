package pratica_03;

public class ArvoreAVL {
    No raiz;

    // Método principal para inserir na árvore (usado no Main)
    public void inserir(int codigo) {
        raiz = inserirRecursivo(raiz, codigo);
    }

    private No inserirRecursivo(No no, int codigo) {
        // 1. Inserção normal de Árvore Binária de Busca
        if (no == null) return new No(codigo);

        if (codigo < no.codigo)
            no.esquerda = inserirRecursivo(no.esquerda, codigo);
        else if (codigo > no.codigo)
            no.direita = inserirRecursivo(no.direita, codigo);
        else
            return no; // Códigos duplicados não são permitidos

        // 2. Atualiza a altura deste nó
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));

        // 3. Calcula o fator de balanceamento
        int balanceamento = getBalanceamento(no);

        // 4. Casos de Rotação para balancear a árvore
        // Caso Esquerda-Esquerda
        if (balanceamento > 1 && codigo < no.esquerda.codigo)
            return rotacaoDireita(no);

        // Caso Direita-Direita
        if (balanceamento < -1 && codigo > no.direita.codigo)
            return rotacaoEsquerda(no);

        // Caso Esquerda-Direita
        if (balanceamento > 1 && codigo > no.esquerda.codigo) {
            no.esquerda = rotacaoEsquerda(no.esquerda);
            return rotacaoDireita(no);
        }

        // Caso Direita-Esquerda
        if (balanceamento < -1 && codigo < no.direita.codigo) {
            no.direita = rotacaoDireita(no.direita);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    // --- MÉTODOS AUXILIARES DE ROTAÇÃO E ALTURA ---
    private int altura(No no) { return no == null ? 0 : no.altura; }
    private int getBalanceamento(No no) { return no == null ? 0 : altura(no.esquerda) - altura(no.direita); }

    private No rotacaoDireita(No y) {
        No x = y.esquerda;
        No T2 = x.direita;
        x.direita = y;
        y.esquerda = T2;
        y.altura = Math.max(altura(y.esquerda), altura(y.direita)) + 1;
        x.altura = Math.max(altura(x.esquerda), altura(x.direita)) + 1;
        return x;
    }

    private No rotacaoEsquerda(No x) {
        No y = x.direita;
        No T2 = y.esquerda;
        y.esquerda = x;
        x.direita = T2;
        x.altura = Math.max(altura(x.esquerda), altura(x.direita)) + 1;
        y.altura = Math.max(altura(y.esquerda), altura(y.direita)) + 1;
        return y;
    }

    // --- MÉTODOS DE IMPRESSÃO VISUAL DA ÁRVORE ---
    public void imprimirFormatoArvore() {
        System.out.println("\n=== ÁRVORE BINÁRIA BALANCEADA (AVL) ===");
        imprimirVisual(raiz, "", false);
        System.out.println("=======================================\n");
    }

    private void imprimirVisual(No no, String prefixo, boolean isEsquerda) {
        if (no != null) {
            System.out.println(prefixo + (isEsquerda ? "├── " : "└── ") + String.format("%02d", no.codigo));
            imprimirVisual(no.esquerda, prefixo + (isEsquerda ? "│   " : "    "), true);
            imprimirVisual(no.direita, prefixo + (isEsquerda ? "│   " : "    "), false);
        }
    }
}