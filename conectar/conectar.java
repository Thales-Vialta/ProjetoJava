package conectar;
import java.sql.*;
public class conectar {
    public Connection conn = null;
    private final String driver = "org.postgresql.Driver";
    private final String url = "jdbc:postgresql://localhost:5432/locadora";
    private final String login = "postgres";
    private final String senha = "root";
    public boolean getConnection() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, login, senha);
            System.out.println("Conectou...");
            return true;
        } catch (ClassNotFoundException | SQLException erro) {
            System.out.println("Driver não encontrado" + erro.toString());
            return false;
        }}
    public void close() {
        try {conn.close();
            System.out.println("Desconectou...");
        } catch (SQLException erro) {
        }}}
