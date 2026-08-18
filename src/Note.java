public class Note {

    private int id;
    private int userId;
    private String content;

    // Används när man skapar en NY note (id sätts av databasen)
    public Note(int userId, String content) {
        this.userId = userId;
        this.content = content;
    }

    // Används när man LÄSER en note från databasen (id finns redan)
    public Note(int id, int userId, String content) {
        this.id = id;
        this.userId = userId;
        this.content = content;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}