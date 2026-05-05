package com.sub25;

import java.util.Scanner;

public class Dowhile {

	public static void main(String[] args) {
	
		
		int userChoice ;
		
		Scanner  scanner = new Scanner(System. in);
		
		
		do {
			System.out.println("Press 1 to Add data : ");
			System.out.println("Press 2 to view data : ");
			System.out.println("Press 3 to update data : ");
			System.out.println("Press 4 to delete data : ");
			
			
			System.out.println("Press 5 to To exit : ");

            
			System.out.println("Enter your Choice: [1-4 5 to exit]");
			
			userChoice = scanner.nextInt();
		
		
            switch(userChoice) {
		
		    case 1:
			    System.out.println("1. Adding data : you presed : " + userChoice);
		 	    break;
		    case 2:
			    System.out.println("2. View data : you presed : " + userChoice);
			    break;
		    case 3:	
			    System.out.println("3. update data : you presed : " + userChoice);
			    break;
		    case 4:
			    System.out.println("4. delete data : you presed : " + userChoice);
			    break;
		    case 5:
			    System.out.println("5. Exitting : you presed : " + userChoice);
			    break;
		    default:
			    System.out.println("Enter a valid choice");
            }
        } while	( userChoice !=5 );
		scanner.close();

	}

}
