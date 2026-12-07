import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Producer-Consumer — pattern concurrence le plus demande au tableau.
 *
 * Un buffer borne. Producteurs put, consommateurs take.
 * wait/notify (ou BlockingQueue en prod : ArrayBlockingQueue).
 *
 * Conditions :
 *  - buffer plein  -> producteurs wait
 *  - buffer vide   -> consommateurs wait
 *  - always while, jamais if (spurious wakeup)
 *  - notifyAll : un producteur ne doit pas reveiller un autre producteur
 *
 * En prod : java.util.concurrent.BlockingQueue, pas wait/notify a la main.
 * On l'ecrit ici pour l'entretien.
 */
public class ProducerConsumer {

    public static final class BoundedBuffer<T> {
        private final Queue<T> queue = new ArrayDeque<>();
        private final int capacity;

        public BoundedBuffer(int capacity) {
            this.capacity = capacity;
        }

        public synchronized void put(T item) throws InterruptedException {
            while (queue.size() == capacity) {
                wait(); // relache le monitor, reprend quand notifie
            }
            queue.add(item);
            notifyAll(); // reveille les consommateurs (buffer plus vide)
        }

        public synchronized T take() throws InterruptedException {
            while (queue.isEmpty()) {
                wait();
            }
            T item = queue.remove();
            notifyAll(); // reveille les producteurs (une place s'est liberee)
            return item;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.put(i);
                    System.out.println("produit " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("consomme " + buffer.take());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}
