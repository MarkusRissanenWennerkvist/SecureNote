import java.sql.*;
import java.util.ArrayList;

public class NoteService {

    public void CreateNote(int userId, String content){
        String sql = "INSERT INTO notes (user_id, content) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1,userId);
            stmt.setString(2, content);
            stmt.executeUpdate();

            System.out.println("Note created successfully");

        }catch (SQLException e){
            System.out.println("Could not create note: " + e.getMessage());
        }

    }

    public ArrayList<Note> GetNotesForUser(int userId){
        ArrayList<Note> notes = new ArrayList<>();
        String sql = "SELECT * FROM notes WHERE user_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                Note note = new Note(rs.getInt("id"), rs.getInt("user_id"), rs.getString("content"));
                notes.add(note);
            }

        }catch (SQLException e) {
            System.out.println("Could not fetch note: " + e.getMessage());
        }

        return notes;

    }

}
