package Utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DBUtils {
    static Connection connection;
    static Statement statement;
    static ResultSet rset;

    public static void createConnection() {
        try {
            connection = DriverManager.getConnection(
                    ConfigReader.getPropertyValue("db.url"),
                    ConfigReader.getPropertyValue("db.username"),
                    ConfigReader.getPropertyValue("db.password")
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Map<String, String>> getDbDataIntoListMap(String query) {
        List<Map<String, String>> dbListMap = new ArrayList<>();
        try {
            statement = connection.createStatement();
            rset = statement.executeQuery(query);
            ResultSetMetaData rsetMetaData = rset.getMetaData();

            while (rset.next()) {
                Map<String, String> rowMap = new HashMap<>();
                for (int i = 1; i <= rsetMetaData.getColumnCount(); i++) {
                    rowMap.put(rsetMetaData.getColumnName(i), rset.getString(i));
                }
                dbListMap.add(rowMap);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dbListMap;
    }

    public static void closeConnection() {
        try {
            if (rset != null) rset.close();
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
