package it.alessandrochiarugi.repositories;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import it.alessandrochiarugi.configs.DatabaseConnection;
import it.alessandrochiarugi.models.Mission;

public class MissionRepository {
	
	private ArrayList<Mission> missions;
	
	
	//Constructor
	public MissionRepository() 
	{
		this.missions = new ArrayList<Mission>();
	}
	
	
	public ArrayList<Mission> queryHandler(String query) {
		this.missions.clear();
		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			Statement stmt = connection.createStatement();
			ResultSet result = stmt.executeQuery(query);
			
			while (result.next()) 
			{
				int id = result.getInt("id");
				String name = result.getString("name");
				
				Mission mission = new Mission(id, name);
				
				this.missions.add(mission);
			}
			connection.close();
			return this.missions;
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
			return null;
		}
	}
	
	//Select all query
	public ArrayList<Mission> findAll() {
		String query = "SELECT * FROM missions";
		return this.queryHandler(query);
	}
}
