
public class Pilha implements TAD_Pilha {
    private int topo;
    private int MAX;
    private Object memo[];

    public Pilha(int qtde) {
        topo = -1;
        MAX = qtde;
        memo = new Object[MAX];
    }

    public boolean isEmpty() { return (topo == -1); }
    public boolean isFull() { return (topo == MAX - 1); }

    public Object push(Object x) {
        if (!isFull()) {
            memo[++topo] = x;
            return x;
        }
        return null;
    }

    public Object pop() {
        if (!isEmpty()) return memo[topo--];
        return null;
    }

    public Object top() {
        if (!isEmpty()) return memo[topo];
        return null;
    }

    public String toString() {
        if (isEmpty()) return "Pilha Vazia!";
        String msg = "";
        for (int i = 0; i <= topo; i++) {
            msg += "\n  " + memo[i].toString();
        }
        return "P: [" + msg + "\n]";
    }
}