package customer_loyalty_program.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Provides a connection to the database.
 * Reads the connection settings from DbCredentials, so no passwords are written in this class.
 */
public class DbConnector {

    /**
     * Opens a new connection to the database using the settings in DbCredentials.
     * The caller must close the connection, ideally with try-with-resources.
     *
     * @return an open connection to the database
     * @throws SQLException if the connection cannot be made
     */

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DbCredentials.getUrl(),
                DbCredentials.getUser(),
                DbCredentials.getPassword()
        );
    }
}
