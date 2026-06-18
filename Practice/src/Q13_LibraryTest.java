//Anil Dhungana Student Id- 116292
public class Q13_LibraryTest {
    public static void main(String[] args) {
        // Create an array of Searchable items
        Q13_Searchable[] library = {
                new Q13_EBook("Java Guide", "Learn inheritance, polymorphism, and interfaces in Java."),
                new Q13_PhysicalBook("History of Nepal", "Shelf 4-B")
        };
        // Defining the target
        String query = "Java";
        System.out.println("Searching for: " + query);
        System.out.println("----------------------------");

        // Loop through the library and invoke search on each
        for (Q13_Searchable item : library) {
            item.search(query);
        }
    }
}