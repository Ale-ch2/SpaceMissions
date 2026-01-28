package it.alessandrochiarugi.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import it.alessandrochiarugi.configs.DatabaseConnection;
import it.alessandrochiarugi.exceptions.DatabaseException;
import it.alessandrochiarugi.models.Mission;

public class MissionRepository {
	
	private ArrayList<Mission> missions;
	
	//Constructor
	public MissionRepository() 
	{
		this.missions = new ArrayList<Mission>();
	}
	
	
	public ArrayList<Mission> queryHandler(String query) throws DatabaseException {
		this.missions.clear();
		try 
		{
			Connection connection = DatabaseConnection.getConnection();
			Statement stmt = connection.prepareStatement(query);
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
			throw new DatabaseException("Errore connessione db");
		}
	}
	
	//Select all query
	public ArrayList<Mission> findAll() throws DatabaseException {
		String query = "SELECT * FROM space_missions";
		return this.queryHandler(query);
	}
	
	
	//STATEMENTS PREPARATI
	public int deleteById(int id) throws DatabaseException {
		int affectedRows = 0;
		try 
		{
			String query = "DELETE FROM space_missions WHERE id = ?";
			
			//ATTENZIONE AL PreparedStatement
			Connection connection = DatabaseConnection.getConnection();
			PreparedStatement stmt = connection.prepareStatement(query);
			
			//Sostituisco il primo punto di domanda nella query con id, valore passato come argomento
			stmt.setInt(1, id);
			
			//Esegue query con parametro già sostituito
			affectedRows = stmt.executeUpdate();
		} 
		catch (SQLException e) 
		{
			throw new DatabaseException("Errore connessione db");
		}
		return affectedRows;
	}
	
	public void insert(String name) throws DatabaseException {
		String query = "INSERT INTO space_missions (name) VALUES (?)";
		try 
		{
			Connection conn = DatabaseConnection.getConnection();
			PreparedStatement stmt = conn.prepareStatement(query);
			
			stmt.setString(1, name);
		    stmt.executeUpdate();
		} 
		catch (SQLException e) 
		{
			throw new DatabaseException("Errore connessione db");
		}
	}
	
	public int update(int id, String name) throws DatabaseException {
		String query = "UPDATE space_missions SET name = ? WHERE id = ?";
		int affectedRows = 0;
		try 
		{
			Connection conn = DatabaseConnection.getConnection();
			PreparedStatement stmt = conn.prepareStatement(query);
			
			stmt.setString(1, name);
			stmt.setInt(2, id);
			
			affectedRows = stmt.executeUpdate();
		} 
		catch (SQLException e) 
		{
			throw new DatabaseException("Errore connessione db");
		}
		return affectedRows;
	}
}
