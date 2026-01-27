package it.alessandrochiarugi;

import java.util.Scanner;

import it.alessandrochiarugi.exceptions.EmptyResultException;
import it.alessandrochiarugi.services.MissionService;

public class SpaceMissionApplication {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		MissionService ms = new MissionService();
		
		boolean isRunning = true;
		
		System.out.println("1. Visualizza tutte le missioni");
		System.out.println("0. Esci");
		
		while (isRunning) 
		{
			int choice = scanner.nextInt();
			scanner.nextLine();
			
			switch (choice) {
			case 1:
				try 
				{
					ms.display(ms.getMissions());
				} 
				catch (EmptyResultException e) 
				{
					System.out.println(e.getMessage());
				}
				break;
			case 0:
				isRunning = false;
				System.out.println("Arrivederci");
				break;

			default:
				break;
			}
		}
		scanner.close();
	}
	
}
