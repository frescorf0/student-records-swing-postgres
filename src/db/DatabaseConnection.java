package db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection{
	private final String url;
	private final String user;
	private final String password;
	
	public DatabaseConnection() {
		Properties props = loadProperties();
		this.url = resolveValue("DB_URL", props, "db.url");
		this.user = resolveValue("DB_USER", props, "db.user");
		this.password = resolveValue("DB_PASSWORD", props, "db.password");
	}
	
	public Connection getConnection() throws SQLException{
		return DriverManager.getConnection(url,user,password);
	}
	
	public static Properties loadProperties() {
		Properties props = new Properties();
		Path localConfig = Paths.get("config.properties");
		if(Files.exists(localConfig)) {
			try (InputStream in = Files.newInputStream(localConfig)){
				props.load(in);
				return props;
			} catch (IOException ignored) {
			}
		}
		try (InputStream in = DatabaseConnection.class.getClassLoader().getResourceAsStream("config.properties")) {
			if (in != null) {
				props.load(in);
			}
		} catch (IOException ignored) {
		}
		return props;
	}

	private static String resolveValue(String envKey, Properties props, String propKey) {
		String envValue = System.getenv(envKey);
		if (envValue != null && !envValue.isEmpty()) {
			return envValue.trim();
		}
		String propValue = props.getProperty(propKey);
		if (propValue != null && !propValue.isEmpty()) {
			return propValue.trim();
		}
		throw new IllegalStateException("Missing database configuration: " + envKey + " / " + propKey);
	}
		
}