import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewMovies extends JFrame {
    JTable table;
    DefaultTableModel model;

    public ViewMovies() {
        setTitle("Admin - View Movies");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        model = new DefaultTableModel(new String[]{"ID", "Title", "Genre", "Rating", "Year"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table));

        loadMovies();
        setVisible(true);
    }

    private void loadMovies() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM movies")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getFloat("rating"),
                    rs.getInt("year")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ViewMovies();
    }
}
