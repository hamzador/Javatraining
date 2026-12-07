import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Min Stack : stack classique + getMin() en O(1).
 *
 * Enonce : push, pop, top, getMin, tous en O(1).
 *
 * Idee : deux piles. data = la stack normale.
 * mins = le minimum courant a chaque niveau.
 * Quand on push x, on empile aussi min(x, mins.peek()).
 *
 * Variante espace : n'empiler dans mins que si x <= min courant.
 * Attention au DOUBLON du minimum : il faut <= et pas <, sinon
 * le 2e min identique n'est pas trace et pop le casse.
 *
 * Piege : getMin apres pop du minimum. Sans 2e pile, on devrait
 * rescanner -> O(n), ce qui viole la contrainte.
 */
public class MinStack {

    private final Deque<Integer> data = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();

    public void push(int val) {
        data.addFirst(val);
        if (mins.isEmpty()) {
            mins.addFirst(val);
        } else {
            mins.addFirst(Math.min(val, mins.peekFirst()));
        }
    }

    public void pop() {
        data.removeFirst();
        mins.removeFirst();
    }

    public int top() {
        return data.peekFirst();
    }

    public int getMin() {
        return mins.peekFirst();
    }

    public static void main(String[] args) {
        MinStack s = new MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin()); // -3
        s.pop();
        System.out.println(s.top());    // 0
        System.out.println(s.getMin()); // -2
    }
}
