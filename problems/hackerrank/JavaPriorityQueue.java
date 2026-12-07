import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * HackerRank — Java Priority Queue.
 *
 * Enonce : evenements ENTER name CGPA id / SERVED.
 * File d'attente etudiants. Priorite :
 *  1) CGPA decroissant
 *  2) nom alphabetique croissant
 *  3) id croissant
 * SERVED = poll. A la fin, noms restants dans l'ordre de priorite.
 *
 * PriorityQueue + Comparator. Puis vider dans une liste.
 *
 * Piege : egalite CGPA : String.compareTo (case sensitive).
 * Comparator.comparing(Student::getCgpa).reversed()
 *           .thenComparing(Student::getName)
 *           .thenComparingInt(Student::getId)
 * Un max-heap "maison" sur un seul champ rate les tie-break.
 */
public class JavaPriorityQueue {

    public static final class Student {
        final int id;
        final String name;
        final double cgpa;

        Student(int id, String name, double cgpa) {
            this.id = id;
            this.name = name;
            this.cgpa = cgpa;
        }
    }

    public static List<String> getStudents(List<String> events) {
        Comparator<Student> order = Comparator
                .comparingDouble((Student s) -> s.cgpa).reversed()
                .thenComparing(s -> s.name)
                .thenComparingInt(s -> s.id);
        PriorityQueue<Student> pq = new PriorityQueue<>(order);

        for (String event : events) {
            if (event.startsWith("ENTER")) {
                String[] p = event.split(" ");
                pq.add(new Student(Integer.parseInt(p[3]), p[1], Double.parseDouble(p[2])));
            } else {
                pq.poll();
            }
        }
        List<String> remaining = new ArrayList<>();
        while (!pq.isEmpty()) {
            remaining.add(pq.poll().name);
        }
        return remaining;
    }

    public static void main(String[] args) {
        List<String> events = List.of(
                "ENTER John 3.75 50",
                "ENTER Mark 3.8 24",
                "ENTER Shafaet 3.7 35",
                "SERVED",
                "SERVED",
                "ENTER Samiha 3.85 36",
                "SERVED",
                "ENTER Ashley 3.9 42",
                "ENTER Maria 3.6 46",
                "ENTER Anik 3.95 49",
                "ENTER Dan 3.95 50",
                "SERVED"
        );
        System.out.println(getStudents(events));
        // Dan, Ashley, Shafaet, Maria
    }
}
