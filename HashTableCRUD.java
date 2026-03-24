import java.util.*;

class HashTableCRUD {
    public static void main(String args[]) {
        // Create
        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(1, "India");
        ht.put(2, "Russia");
        ht.put(3, "South Africa");

        System.out.println("After Adding: " + ht);

        // Read
        System.out.println("Read Elements from Hashtable:");
        for (Map.Entry<Integer, String> entry : ht.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Update
        ht.put(3, "UK"); // replaces value for key 3
        System.out.println("Updated Hashtable: " + ht);

        // Delete
        ht.remove(2);
        System.out.println("After Deletion: " + ht);

     
        System.out.println("Contains key 1? " + ht.containsKey(1));
        System.out.println("Contains value 'India'? " + ht.containsValue("India"));
        System.out.println("Size of Hashtable: " + ht.size());
    }


}