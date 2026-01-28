package it.alessandrochiarugi.services;

import java.util.ArrayList;

import it.alessandrochiarugi.constants.MessageConstants;
import it.alessandrochiarugi.exceptions.DatabaseException;
import it.alessandrochiarugi.exceptions.EmptyResultException;
import it.alessandrochiarugi.exceptions.RecordNotFoundExeption;
import it.alessandrochiarugi.models.Mission;
import it.alessandrochiarugi.repositories.MissionRepository;

public class MissionService {
	
	private MissionRepository missionRepository = new MissionRepository();
	
	
	public ArrayList<Mission> getMissions() throws EmptyResultException, DatabaseException {
		ArrayList<Mission> missions = this.missionRepository.findAll();
		
		if (missions.isEmpty()) 
		{
			throw new EmptyResultException(MessageConstants.EMPTY_RESULT);
		}
		return missions;
	}
	
	//DELETE RECORD stmt.executeUpdate() returna uno 0 se non cancella nessun record e 1 o più per ogni record cancellato
	// posso usarlo a mio vantaggio
	public void deleteById(int id) throws RecordNotFoundExeption, DatabaseException {
		int affectedRows = this.missionRepository.deleteById(id);
	
		this.checkIdExists(affectedRows, id);
	}
	
	public void display(ArrayList<Mission> missions) {
		for (Mission mission : missions) {
			System.out.println(mission);
		}
	}
	
	public void insert(String nome) throws DatabaseException {
		this.missionRepository.insert(nome);
	}
	
	public void update(int id, String name) throws RecordNotFoundExeption, DatabaseException {
		int affectedRows = this.missionRepository.update(id, name);
		this.checkIdExists(affectedRows, id);
		
	}
	
	private void checkIdExists(int affectedRows, int id) throws RecordNotFoundExeption {
		if (affectedRows == 0) {
			throw new RecordNotFoundExeption(String.format(MessageConstants.RECORD_NOT_FOUND, id)); //!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
		}
	}
	
}
