import java.util.*;

/**
 * Supporting class for the HashMap data structure.
 * Stores and manages Person objects using their IDs as keys.
 * Provides methods to add, remove, search, and print people
 * in ascending ID order.
 * @author Brynn Gioia
 * @version 11/16/2026
 * 
 */

public class HashMap {

    // Stores each Person using their ID as the key
    private java.util.HashMap<Integer, Person> people;

    // Constructor
    public HashMap() {
        people = new java.util.HashMap<>();
    }

    /**
     * Prints all people in ascending ID order
     *
     * @param verbose true to print full data for each person,
     *                false to print only ID and Name
     */

	public void printMap(boolean verbose) {
	
	    // Get all IDs from the HashMap
	    ArrayList<Integer> ids = new ArrayList<>(people.keySet());
	
	    // Sort IDs in ascending order
	    java.util.Collections.sort(ids);
	
	    // Print people in ascending ID order
	    for (int id : ids) {
	
	        Person person = people.get(id);
	
	        if (verbose) {
	
	            System.out.println(
	                person.getId() + ", " +
	                person.getFirst() + " " +
	                person.getLast() +
	                "\nResearch Interest: " + person.getInterest() +
	                "\nResearch Keywords: " + person.getKeywords() +
	                "\nAvailability: " + person.getAvailability()
	            );
	
	        } 
	        else {
	
	            System.out.println(
	                person.getId() + ", " + person.getName()
	            );
	        }
	    }
	}


    /**
     * Adds a Person to the HashMap
     *
     * @param person The Person to add
     */
    public void addPerson(Person person) {
        people.put(person.getId(), person);
    }

    /**
     * Removes a Person using their ID
     *
     * @param id The ID of the Person to remove
     */
    public void removePerson(int id) {
        people.remove(id);
    }

    /**
     * Finds a Person using their ID
     *
     * @param id The ID of the Person to find
     * @return The Person associated with the ID
     */
    public Person getPerson(int id) {
        return people.get(id);
    }

    /**
     * Returns the number of people in the HashMap
     */
    public int size() {
        return people.size();
    }

    /**
     * Checks whether a Person exists
     *
     * @param id The ID to search for
     * @return true if the ID exists
     */
    public boolean containsPerson(int id) {
        return people.containsKey(id);
    }

    @Override
    public String toString() {
        return people.toString();
    }
}