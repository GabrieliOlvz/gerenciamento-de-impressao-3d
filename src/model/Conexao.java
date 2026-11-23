
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


/**
 *
 * @author Gabrieli
 */
public class Conexao {

    private static final String URL =
            "jdbc:sqlite:impressao3d.db";

    public static Connection conectar() throws SQLException {

        Connection conexao =
                DriverManager.getConnection(URL);

        try (Statement stmt = conexao.createStatement()) {

            stmt.execute("PRAGMA foreign_keys = ON");

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS impressoes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    modelo VARCHAR(100) NOT NULL,
                    material VARCHAR(50),
                    cor VARCHAR(50),
                    quantidade INTEGER,
                    filamento REAL,
                    horas INTEGER,
                    minutos INTEGER,
                    status VARCHAR(30)
                )
            """);

        } catch (SQLException e) {
            conexao.close();
            throw e;
        }

        return conexao;
    }
}
