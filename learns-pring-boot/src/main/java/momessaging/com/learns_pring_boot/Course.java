package momessaging.com.learns_pring_boot;

public class Course {
    private String id;
    private String book;
    private String author;

    public String getBook() {
        return book;
    }
    public void setBook(String book) {
        this.book = book;
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    @Override
    public String toString() {
        return "Course{}";
    }

    public Course(String id, String book, String author) {
       this.id=id;
       this.book=book;
       this.author=author;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
