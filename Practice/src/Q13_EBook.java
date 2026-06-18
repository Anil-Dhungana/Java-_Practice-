//Anil Dhungana Student Id- 116292
public class Q13_EBook implements Q13_Searchable {
    private String title;
    private String textContent;

    // Constructor to initialize the EBook
    public Q13_EBook(String title, String textContent) {
        this.title = title;
        this.textContent = textContent;
    }
    public void search(String keyword) {
        // Digital search looks for text within the document
        if (textContent.contains(keyword)) {
            System.out.println("EBook [" + title + "]: Found keyword '" + keyword + "' in file content.");
        } else {
            System.out.println("EBook [" + title + "]: Keyword not found in file content.");
        }
    }
}
