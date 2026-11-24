
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.io.PrintStream;
import java.io.OutputStream;

/**
 * Measures the step complexity of the custom Binary Search Tree
 * and HashMap data structures.
 *
 * Tests Add, Find, Update, Remove, and Print operations.
 *
 * @author Benjamin Huynh, Sidney Patterson, Brynn Gioia
 * @version 11/23/2026
 */
public class ResearchRepositoryPerformanceTest {

    private static final int HASHMAP_REPS = 5;

    private static final int[] BST_SIZES = {
        2000, 4000, 8000, 16000, 32000
    };

    private static final int[] HASHMAP_SIZES = {
        2000, 4000, 8000, 16000, 32000
    };

    public static void main(String[] args) {

        // BINARY SEARCH TREE

        System.out.println("\nBINARY SEARCH TREE PERFORMANCE");

        System.out.println("\nRANDOMIZED INSERTION");

        runBSTTests(false);

        System.out.println("\nSEQUENTIAL INSERTION");

        runBSTTests(true);

        // HASHMAP

        System.out.println("\nHASHMAP PERFORMANCE");

        hashMapAllTests();

    }

    // CREATE PERSON

    public static Person createPerson(int id) {

        return new Student(
            id,
            "First" + id,
            "Last" + id,
            "Computer Science",
            null, new ArrayList<String>(),
            "9:00 AM",
            "5:00 PM"
        );

    }

    private static void runBSTTests(boolean sequential) {

        System.out.println(
            "Size, Add, Find, Update, Remove, Print"
        );

        for (int size : BST_SIZES) {

            ArrayList<Integer> ids = new ArrayList<>();

            for (int i = 1; i <= size; i++) {

                ids.add(i);

            }

            if (!sequential) {

                Collections.shuffle(ids, new Random(42));

            }

            Node root = null;

            try {

                // ADD

                Node.resetStepCounter();

                for (int id : ids) {

                    root = Node.add(createPerson(id), root);

                }

                long addSteps = Node.getStepCounter();

                // FIND

                Node.resetStepCounter();

                for (int id = 1; id <= size; id++) {

                    Node.findByID(id, root);

                }

                long findSteps = Node.getStepCounter();

                // UPDATE

                Node.resetStepCounter();

                for (int id = 1; id <= size; id++) {

                    root = Node.update(id, root, createPerson(id));

                }

                long updateSteps = Node.getStepCounter();

                // REMOVE HALF

                Node.resetStepCounter();

                for (int id = 1; id <= size; id += 2) {

                    root = Node.remove(id, root);

                }

                long removeSteps = Node.getStepCounter();

                // PRINT

                Node.resetStepCounter();

                PrintStream originalOut = System.out;

                try {

                    System.setOut(
                        new PrintStream(
                            new OutputStream() {
                                public void write(int b) {
                                }
                            }
                        )
                    );

                    Node.printTree(root, false);

                } 
                finally {

                    System.setOut(originalOut);

                }

                long printSteps = Node.getStepCounter();

                // RESULTS

                System.out.println(
                    size + ", " +
                    addSteps + ", " +
                    findSteps + ", " +
                    updateSteps + ", " +
                    removeSteps + ", " +
                    printSteps
                );

            } catch (StackOverflowError e) {

                System.out.println(
                    size + ", STACK OVERFLOW, Remaining tests skipped"
                );

                break;

            }

        }

    }


    // HASHMAP TESTS

    /**
     * Tests HashMap operations and averages five repetitions.
     */

    public static void hashMapAllTests() {


        System.out.println();

        System.out.println("Size, FindByID, Add, Update, Remove, PrintMap");

        for (int n : HASHMAP_SIZES) {

            long totalFindSteps = 0;

            long totalAddSteps = 0;

            long totalUpdateSteps = 0;

            long totalRemoveSteps = 0;

            long totalPrintSteps = 0;

            for (int r = 0; r < HASHMAP_REPS; r++) {

                // FIND

                HashMap map = createMap(n);

                map.resetStepCounter();

                for (int i = 1; i <= n; i++) {

                    map.findByID(i);

                }

                totalFindSteps += map.getStepCounter();

                // ADD

                map = new HashMap();

                map.resetStepCounter();

                for (int i = 1; i <= n; i++) {

                    map.add(createPerson(i));

                }

                totalAddSteps += map.getStepCounter();

                // UPDATE

                map = createMap(n);

                map.resetStepCounter();

                for (int i = 1; i <= n; i++) {

                    map.update(i, createPerson(i));

                }

                totalUpdateSteps += map.getStepCounter();

                // REMOVE HALF THE NODES

                map = createMap(n);

                map.resetStepCounter();

                for (int i = 1; i <= n; i += 2) {

                    map.remove(i);

                }

                totalRemoveSteps += map.getStepCounter();

                // PRINT

                map = createMap(n);

                // Remove the same half of the records
                // that were removed in the other tests.

                for (int i = 1; i <= n; i += 2) {

                    map.remove(i);

                }

                map.resetStepCounter();

                PrintStream originalOut = System.out;

                try {

                    System.setOut(
                        new PrintStream(
                            new OutputStream() {
                                public void write(int b) {
                                }
                            }
                        )
                    );

                    map.printMap(false);

                    totalPrintSteps += map.getStepCounter();

                } 
                finally {

                    System.setOut(originalOut);

                }

            }

            // DISPLAY RESULTS

            System.out.println(
                n + ", " +
                totalFindSteps / HASHMAP_REPS + ", " +
                totalAddSteps / HASHMAP_REPS + ", " +
                totalUpdateSteps / HASHMAP_REPS + ", " +
                totalRemoveSteps / HASHMAP_REPS + ", " +
                totalPrintSteps / HASHMAP_REPS
            );

        }

    }

    // CREATE HASHMAP

    /**
     * Creates and populates the custom HashMap.
     *
     * @param size Number of people to add
     * @return A populated HashMap
     */

    public static HashMap createMap(int size) {

        HashMap map = new HashMap();

        for (int i = 1; i <= size; i++) {

            map.add(createPerson(i));

        }

        return map;

    }

}