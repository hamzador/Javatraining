import java.util.HashMap;
import java.util.Map;

/**
 * LRU Cache — LE probleme "design" d'entretien Java.
 *
 * Enonce : cache de capacite fixe. get(key) et put(key, value) en O(1).
 * Si le cache est plein, on evince la cle la moins recemment utilisee (LRU).
 * Un get OU un put reussi compte comme un "usage".
 *
 * Structure : HashMap<key, Node> + liste doublement chainee.
 *  - HashMap : acces O(1) au noeud
 *  - Liste   : ordre d'usage. Tete = MRU (most recent), queue = LRU.
 *
 * LinkedHashMap(true) fait exactement ca en Java (accessOrder).
 * En entretien on demande souvent de le REIMPLEMENTER pour prouver
 * qu'on comprend. LinkedHashMap est une bonne reponse de suivi.
 *
 * Pieges :
 *  - oublier de moveToHead sur get
 *  - capacite 1
 *  - put d'une cle deja presente : UPDATE + move, PAS un 2e noeud
 *  - evincer PUIS inserer (ou l'inverse avec capacite-check)
 */
public class LRUCache {

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head; // sentinelle MRU
    private final Node tail; // sentinelle LRU

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            moveToHead(node);
            return;
        }
        Node created = new Node(key, value);
        map.put(key, created);
        addToHead(created);
        if (map.size() > capacity) {
            Node lru = popTail();
            map.remove(lru.key);
        }
    }

    private void moveToHead(Node node) {
        remove(node);
        addToHead(node);
    }

    private void addToHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private Node popTail() {
        Node lru = tail.prev;
        remove(lru);
        return lru;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 1
        cache.put(3, 3);                  // evince 2
        System.out.println(cache.get(2)); // -1
        cache.put(4, 4);                  // evince 1
        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 4
    }
}
