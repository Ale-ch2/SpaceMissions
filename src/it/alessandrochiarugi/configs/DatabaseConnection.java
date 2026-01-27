package it.alessandrochiarugi.configs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
	
	private final static String HOST = "localhost";
	private final static String PORT = "3309";
	private final static String USER = "root";
	private final static String PASSWORD = "pippo";
	private final static String NAME = "space_missions";
	
	private final static String URL = "jdbc:mysql://"+HOST+":"+PORT+"/"+NAME;
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
