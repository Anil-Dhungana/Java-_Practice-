//Anil Dhungana Student Id- 116292
public class Q13_PhysicalBook implements Q13_Searchable {
    // Encapsulation
    private String title;
    private String shelfLocation;

    // Constructor to initialize the physical book's
    public Q13_PhysicalBook(String title, String shelfLocation) {
        this.title = title;
        this.shelfLocation = shelfLocation;
    }
    public void search(String keyword) {
        // Physical search looks for keywords in the title or metadata
        if (title.contains(keyword)) {
            System.out.println("PhysicalBook [" + title + "]: Found in library catalog at " + shelfLocation);
        } else {
            System.out.println("PhysicalBook [" + title + "]: Not found by title.");
        }
    }
}