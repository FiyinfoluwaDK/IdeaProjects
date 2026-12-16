import java.time.LocalDateTime;

public class Entry {

    private int id;
    private String title;
    private String body;
    private LocalDateTime dateCreated;

    public Entry(int id, String title, String body) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than 0.");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Body cannot be empty.");
        }

        this.id = id;
        this.title = title;
        this.body = body;
        dateCreated = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void update(String title, String body) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Body cannot be empty.");
        }

        this.title = title;
        this.body = body;
    }
}