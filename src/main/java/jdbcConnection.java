import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcConnection {
    public static void main(String[] args) {
        String DB_URL ="jdbc:postgresql://ep-purple-cherry-bixxc1za-pooler.c-5.ap-southeast-1.aws.neon.tech/neondb?user=neondb_owner&password=npg_T3bSoxPaiy9L&sslmode=require&channelBinding=require";
        String DB_USERNAME ="neondb_owner";
        String DB_PASSWORD="npg_T3bSoxPaiy9L";

        try(Connection connection = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD)){
            System.out.println("Connected : " + !connection.isClosed());
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("Driver: "+ connection.getMetaData().getDriverName());

        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
