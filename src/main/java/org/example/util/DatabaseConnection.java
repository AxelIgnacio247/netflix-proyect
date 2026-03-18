package org.example.util;

import java.sql.*;
import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConnection {
	private static String url = "jdbc:sqlserver://localhost:1433;"+ "databaseName=netflixproject;"+ "user=sa;"+ "password=MariaRojas09;"+ "encrypt=true;"+ "trustServerCertificate=true;";
	private static BasicDataSource pool;
	public static BasicDataSource getInstance() throws SQLException{
		if(pool == null) {
			pool = new BasicDataSource();
			pool.setUrl(url);
			pool.setInitialSize(3);
			pool.setMinIdle(3);
			pool.setMaxIdle(10);
			pool.setMaxTotal(10);
		}
		return pool;
	}
	public static Connection getConnection() throws SQLException{
		return getInstance().getConnection();
	}
}
