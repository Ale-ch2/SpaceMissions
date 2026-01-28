package it.alessandrochiarugi;

import java.util.InputMismatchException;
import java.util.Scanner;

import it.alessandrochiarugi.constants.MessageConstants;
import it.alessandrochiarugi.exceptions.DatabaseException;
import it.alessandrochiarugi.exceptions.EmptyResultException;
import it.alessandrochiarugi.exceptions.RecordNotFoundExeption;
import it.alessandrochiarugi.services.MissionService;

public class SpaceMissionApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MissionService ms = new MissionService();
        boolean isRunning = true;

        while (isRunning) 
        {
            try 
            {
                System.out.println("1. Visualizza tutte le missioni");
                System.out.println("2. Cancella missione");
                System.out.println("3. Inserisci missione");
                System.out.println("4. Aggiorna missione");
                System.out.println("0. Esci");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1 -> 
                    {
                    	
                        ms.display(ms.getMissions());
                        
                    }

                    case 2 -> 
                    {
                    	
                        System.out.println("Inserisci id missione da cancellare");
                        int idToDelete = scanner.nextInt();
                        scanner.nextLine();

                        ms.deleteById(idToDelete);
                        System.out.println("Missione " + idToDelete + " cancellata con successo");
                        
                    }

                    case 3 -> 
                    {
                    	
                        System.out.println("Inserisci il nome della missione");
                        String nameToInsert = scanner.nextLine();

                        ms.insert(nameToInsert);
                        System.out.println("Missione " + nameToInsert + " inserita con successo");
                        
                    }

                    case 4 -> 
                    {
                    	
                        System.out.println("Inserisci id del record da aggiornare");
                        int idToUpdate = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Inserisci il nome con cui aggiornare la missione");
                        String nameToUpdate = scanner.nextLine();

                        ms.update(idToUpdate, nameToUpdate);
                        System.out.println(String.format(MessageConstants.MISSION_UPDATE_OK, idToUpdate, nameToUpdate));
                        
                    }

                    case 0 -> 
                    {
                    	
                        isRunning = false;
                        System.out.println("Arrivederci");
                        
                    }

                    default -> System.out.println("Scelta non valida");
                }

            }
            catch (RecordNotFoundExeption | EmptyResultException | DatabaseException e) {
				System.out.println(e.getMessage());
			}
            catch (InputMismatchException e) {
				System.out.println("Input non valido");
				scanner.nextLine();
			}
            catch (Exception e) {
				System.out.println("Errore");
			}
           
        }
        scanner.close();
    }
}