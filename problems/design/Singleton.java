/**
 * Singleton — question de DESIGN Java quasi-systematique.
 *
 * Objectif : UNE seule instance, acces global, thread-safe.
 *
 * Pieges a connaitre (on les pose TOUS) :
 *  1) lazy non synchronise : race, 2 instances
 *  2) synchronized sur getInstance : correct mais lent (lock a chaque appel)
 *  3) double-checked locking SANS volatile : instruction reordering,
 *     un thread peut voir une instance partiellement construite
 *  4) reflexion : setAccessible + newInstance casse le singleton
 *  5) serialisation : readObject cree une NOUVELLE instance
 *     -> il faut readResolve() qui renvoie INSTANCE
 *  6) clone() si on etend Cloneable
 *
 * Meilleure reponse moderne :
 *  - enum (Joshua Bloch) : thread-safe, anti-reflexion, anti-serialisation
 *  - ou holder class (Bill Pugh) : lazy + thread-safe sans synchronized
 */
public class Singleton {

    /** 1. Enum : la forme la plus sure en Java. */
    public enum EnumSingleton {
        INSTANCE;

        public void doWork() {
            System.out.println("enum singleton");
        }
    }

    /**
     * 2. Holder (lazy initialization holder class).
     * La classe interne n'est chargee que lors du premier getInstance().
     * Le classloader garantit le happens-before (thread-safe).
     */
    public static final class HolderSingleton {
        private HolderSingleton() {
        }

        private static class Holder {
            private static final HolderSingleton INSTANCE = new HolderSingleton();
        }

        public static HolderSingleton getInstance() {
            return Holder.INSTANCE;
        }
    }

    /**
     * 3. Double-checked locking : il FAUT volatile.
     * Sans volatile, le compileur / CPU peut publier la reference
     * avant la fin du constructeur.
     */
    public static final class DclSingleton {
        private static volatile DclSingleton instance;

        private DclSingleton() {
        }

        public static DclSingleton getInstance() {
            if (instance == null) {                 // 1er check, sans lock
                synchronized (DclSingleton.class) {
                    if (instance == null) {         // 2e check, avec lock
                        instance = new DclSingleton();
                    }
                }
            }
            return instance;
        }
    }

    /** 4. Eager : simple, thread-safe, mais cree meme si jamais utilise. */
    public static final class EagerSingleton {
        private static final EagerSingleton INSTANCE = new EagerSingleton();

        private EagerSingleton() {
        }

        public static EagerSingleton getInstance() {
            return INSTANCE;
        }
    }

    public static void main(String[] args) {
        System.out.println(HolderSingleton.getInstance() == HolderSingleton.getInstance()); // true
        System.out.println(DclSingleton.getInstance() == DclSingleton.getInstance());       // true
        System.out.println(EnumSingleton.INSTANCE == EnumSingleton.INSTANCE);               // true
    }
}
