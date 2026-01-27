package it.alessandrochiarugi.services;

import java.util.ArrayList;

import it.alessandrochiarugi.exceptions.EmptyResultException;
import it.alessandrochiarugi.models.Mission;
import it.alessandrochiarugi.repositories.MissionRepository;

public class MissionService {
	
	public ArrayList<Mission> getMissions() throws EmptyResultException
	{
		MissionRepository ms = new MissionRepository();
		
		ArrayList<Mission> missions = ms.findAll();
		
		if (missions.isEmpty()) 
		{
			throw new EmptyResultException("Nessuna missione presente");
		}
		
		return missions;
	}
	
	public void display(ArrayList<Mission> missions) {
		for (Mission mission : missions) {
			System.out.println(mission);
		}
	}
	
}
