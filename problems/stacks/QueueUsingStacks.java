import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Implement Queue using Stacks.
 *
 * Enonce : FIFO avec deux piles LIFO.
 *
 * Idee amortie O(1) :
 *  - in  : on push les nouveaux
 *  - out : pour peek/pop, si out est vide on DEVERSE tout in dans out
 *    (ca inverse l'ordre => le plus ancien se retrouve au sommet)
 *
 * Chaque element est deplace au plus une fois in -> out.
 * Amortized O(1) par operation, O(n) espace.
 *
 * Piege : deverser a CHAQUE pop (correct mais O(n)).
 * Deverser seulement si out est vide est la version attendue.
 * Ne jamais deverser si out n'est pas vide (on casserait l'ordre).
 */
public class QueueUsingStacks {

    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    public void push(int x) {
        in.addFirst(x);
    }

    public int pop() {
        peek();
        return out.removeFirst();
    }

    public int peek() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.addFirst(in.removeFirst());
            }
        }
        return out.peekFirst();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.push(1);
        q.push(2);
        System.out.println(q.peek());  // 1
        System.out.println(q.pop());   // 1
        System.out.println(q.empty()); // false
    }
}
