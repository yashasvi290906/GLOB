import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class AddMovie extends JFrame {
    JTextField titleField, genreField, ratingField, yearField;

    public AddMovie() {
        setTitle("Add Movie");
        setSize(350, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Title:"); l1.setBounds(30, 30, 80, 25); add(l1);
        titleField = new JTextField(); titleField.setBounds(120, 30, 180, 25); add(titleField);

        JLabel l2 = new JLabel("Genre:"); l2.setBounds(30, 70, 80, 25); add(l2);
        genreField = new JTextField(); genreField.setBounds(120, 70, 180, 25); add(genreField);

        JLabel l3 = new JLabel("Rating:"); l3.setBounds(30, 110, 80, 25); add(l3);
        ratingField = new JTextField(); ratingField.setBounds(120, 110, 180, 25); add(ratingField);

        JLabel l4 = new JLabel("Year:"); l4.setBounds(30, 150, 80, 25); add(l4);
        yearField = new JTextField(); yearField.setBounds(120, 150, 180, 25); add(yearField);

        JButton addBtn = new JButton("Add"); addBtn.setBounds(120, 200, 100, 30); add(addBtn);

        addBtn.addActionListener(e -> addMovie());
        setVisible(true);
    }

    private void addMovie() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO movies (title, genre, rating, year) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, titleField.getText());
            ps.setString(2, genreField.getText());
            ps.setFloat(3, Float.parseFloat(ratingField.getText()));
            ps.setInt(4, Integer.parseInt(yearField.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Movie added successfully!");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding movie.");
        }
    }

    public static void main(String[] args) {
        new AddMovie();
    }
}
