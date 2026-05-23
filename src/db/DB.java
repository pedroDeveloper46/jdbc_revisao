package db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DB {
	
	private static Connection conn = null;
	
	public static Connection getConnection() {
		
		if (conn == null) {
			try {
				
				Properties prop = loadProperties();
				
				String dbUrl = prop.getProperty("dburl");
				
				conn = DriverManager.getConnection(dbUrl, prop);
				
	
				
			} catch (SQLException e) {
				// TODO: handle exception
				
				throw new DbException("Erro de conexão com o banco: " + e.getMessage());
			}
		}
		
		return conn;
	}
	
	public static void closeConnection() {
		
		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				// TODO: handle exception
				
				throw new DbException("Erro ao tentar fechar a conexão com o banco: " + e.getMessage());
				
			}
		}
		
	}
	
	private static Properties loadProperties() {
		try(FileInputStream file = new FileInputStream("db.properties")) {
			
			Properties props = new Properties();
			
			props.load(file);
			
			return props;
			
			
		} catch (IOException e) {
			// TODO: handle exception
			
			throw new DbException("Erro ao ler o Properties:" + e.getMessage());
		}
	}

}
