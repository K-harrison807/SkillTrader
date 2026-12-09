import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Small JDBC helper. The application remains usable in demo mode without MySQL. */
public final class Database {
    private static final String URL = System.getProperty("skilltrader.db.url", "jdbc:mysql://localhost:3306/skilltrader?useSSL=false&serverTimezone=Africa/Johannesburg");
    private static final String USER = System.getProperty("skilltrader.db.user", "root");
    private static final String PASSWORD = System.getProperty("skilltrader.db.password", "");

    private Database() { }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean register(String studentNumber, String fullName, String email, String password) throws SQLException {
        String sql = "INSERT INTO users (student_number, full_name, email, password_hash) VALUES (?, ?, ?, SHA2(?, 256))";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, studentNumber); ps.setString(2, fullName); ps.setString(3, email); ps.setString(4, password);
            return ps.executeUpdate() == 1;
        }
    }

    public static String login(String email, String password) throws SQLException {
        String sql = "SELECT full_name FROM users WHERE email = ? AND password_hash = SHA2(?, 256)";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email); ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getString("full_name") : null; }
        }
    }

    /** Loads the editable profile fields for the current logged-in account. */
    public static UserProfile getProfile(String email) throws SQLException {
        String sql = "SELECT full_name, email, student_number, bio FROM users WHERE email = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new UserProfile(rs.getString("full_name"), rs.getString("email"),
                        rs.getString("student_number"), rs.getString("bio"));
            }
        }
    }

    /** Saves the editable profile fields to the users table. */
    public static boolean updateProfile(String email, String fullName, String bio) throws SQLException {
        String sql = "UPDATE users SET full_name = ?, bio = ? WHERE email = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, bio);
            ps.setString(3, email);
            return ps.executeUpdate() == 1;
        }
    }

    public static final class UserProfile {
        public final String fullName, email, studentNumber, bio;
        public UserProfile(String fullName, String email, String studentNumber, String bio) {
            this.fullName = fullName; this.email = email;
            this.studentNumber = studentNumber; this.bio = bio == null ? "" : bio;
        }
    }
}
