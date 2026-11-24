
import java.util.*;

/**
 * Supporting class for the HashMap data structure.
 *
 * Stores and manages Person objects using their IDs as keys.
 * Provides methods to add, remove, search, and print people
 * in ascending ID order.
 *
 * @author Brynn Gioia
 * @version 11/23/2026
 */
public class HashMap {

    // Stores each Person using their ID as the key

    private java.util.HashMap<Integer, Person> people;

    // Tracks the number of steps performed

    private long stepCounter = 0;

    // Constructor

    public HashMap() {

        people = new java.util.HashMap<>();

    }

    /**
     * Resets the step counter to zero.
     */

    public void resetStepCounter() {

        stepCounter = 0;

    }

    /**
     * Returns the current step count.
     *
     * @return The number of steps performed
     */

    public long getStepCounter() {

        return stepCounter;

    }

    /**
     * Prints all people in ascending ID order.
     *
     * @param verbose true to print full data for each person,
     *                false to print only ID and Name
     */

    public void printMap(boolean verbose) {

        // Get all IDs from the HashMap

        ArrayList<Integer> ids = new ArrayList<>();

        for (Integer id : people.keySet()) {

            stepCounter++;

            ids.add(id);

        }

        // Sort IDs in ascending order

        ids.sort((a, b) -> {

            stepCounter++;

            return Integer.compare(a, b);

        });

        // Print people in ascending ID order

        for (int id : ids) {

            stepCounter++;

            Person person = people.get(id);

            stepCounter++;

            if (verbose) {

                System.out.println(person);

            } else {

                System.out.println(
                    person.getId() + ", " + person.getName()
                );

            }

        }

    }

    /**
     * Finds a Person using their ID.
     *
     * @param id The ID of the Person to find
     * @return The Person associated with the ID,
     *         or null if the ID does not exist
     */

    public Person findByID(int id) {

        stepCounter++;

        return people.get(id);

    }

    /**
     * Adds a Person to the HashMap.
     *
     * @param person The Person to add
     */

    public void add(Person person) {

        stepCounter++;

        people.put(person.getId(), person);

    }

    /**
     * Updates a Person, replacing the value by default,
     * or removing then adding back if the ID changes.
     *
     * @param id The ID of the person to update
     * @param person The new Person to add
     */

    public void update(int id, Person person) {

        if (person.getId() == id) {

            stepCounter++;

            people.replace(id, person);

        } else {

            remove(id);

            add(person);

        }

    }

    /**
     * Removes a Person using their ID.
     *
     * @param id The ID of the Person to remove
     */

    public void remove(int id) {

        stepCounter++;

        people.remove(id);

    }

    /**
     * Returns the number of people in the HashMap.
     *
     * @return The number of people stored
     */

    public int size() {

        return people.size();

    }

    /**
     * Checks whether a Person exists.
     *
     * @param id The ID to search for
     * @return true if the ID exists
     */

    public boolean containsPerson(int id) {

        stepCounter++;

        return people.containsKey(id);

    }

    /**
     * Returns a String representation of the HashMap.
     *
     * @return The HashMap contents
     */

    @Override
    public String toString() {

        return people.toString();

    }

}