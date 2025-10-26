//https://studio.youtube.com/video/7h7t237n7jc/edit
import java.util.Scanner;

// https://youtu.be/KOXNiCJTi3U this is the new video
// author 
// Blessing Thomas

  public class MyCalculator {	
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		boolean turnOnorOff = true;
		String YesorNo = "";
		
		// used a do while loop to allow the calculator to repeat the proccess of standard or scientific if asked or turn off
		do {
		// declared multiple variable using four different databases 	
			String mode = "";
			String operator = "";
			double firstNumber = 0.0;
			double sum = 0.0;
			double subtractions = 0.0;
			double multiply = 1.0;
			double division = 1.0;  
			int numberCount = 0;
			double answer = 0.0;
			double sin = Math.sin(numberCount);
			double cos = Math.cos(numberCount);
			double tan = Math.tan(numberCount);
			
			//======== STANDARD OR SCIENTIFIC SECTION ============================	
			// Main purpose is to make sure Calculator can go into either standar or scientific mode
			System.out.println("Enter the calculator mode: Standard/Scientific?");
		    mode = input.next();
		
			
			while(!mode.equalsIgnoreCase("standard") && !mode.equalsIgnoreCase("scientific")) { // ignore case is to prevent calculator from being case sensitive
			
				 System.out.println("Invalid mode");
				 System.out.println("Please provide standard or scientific");
				 mode = input.next();
				
							 
			}
			
			//=================================================================
		
			
			

			if (mode.equalsIgnoreCase("standard")) { // allows calculator to function in standard mode
			System.out.print("The calculator will operate in standard mode."); // A statement to let user no they are now in standard mode
			System.out.println();
			
			
			System.out.println("Enter '+' for addition, '-' for subtractions, '*' " + "for multiplication, '/' for division"); // gives you the different standard mode math operations that can be used
			   operator = input.next();
			   
			   //This part of the code makes sure users can only use the operator symbol to calculation
			   while(!operator.equals("+") && !operator.equals("-") && !operator.equals("*") && !operator.equals("/")) {
				   System.out.println("Invalid operator " + operator);
				   System.out.println("Enter '+' for addition, '-' for subtractions, '*' " + "for multiplication, '/' for division");
				   operator = input.next();
			   }
			
			   
			   // addition part
			   if (operator.equals("+")) {
			   System.out.println("How many numbers do you want to add?");
			   numberCount = input.nextInt();
			   System.out.println("Enter " + numberCount + " numbers");

			   
			   for (int i = 1; i <= numberCount; i++) {
				   sum = sum + input.nextDouble();
				   answer = sum;
			   }
			   
			   System.out.println("Result: " + answer);
			   
			}
			
			// multiplication part // Had help from CS Lab Tutor Zhara Khan
			   else if (operator.equals("*")) {
			System.out.println("How many numbers do you want to multiply?");
			numberCount = input.nextInt();
			System.out.println("Enter " + numberCount + " numbers");

		   
			for (int i = 1; i <= numberCount; i++) {
				multiply = multiply * input.nextDouble();
				answer = multiply;
				
			}
			System.out.println("Result: " + answer);
		}
			// Subtraction Part
			   // Got help for both substitution and division from tutor  Paul Cogan
			   // Got help with fixing the while loops from tutor Zhara Khan
			   else if(operator.equals("-")) {
				   System.out.println("How many numbers do you want to subtract?");
				   numberCount = input.nextInt();
				   System.out.println("Enter " + numberCount + " numbers");
				   answer = input.nextDouble();
				   
				   for (int i = 0; i < numberCount - 1; i++) {
					   answer = answer - input.nextDouble();
					  
				   }
				   System.out.println("Result: " + answer);
			   }
			    
			   // Division Part
			   else if(operator.equals("/")) {
				   System.out.println("How many numbers do you want to divide?");
				   numberCount = input.nextInt();
				   System.out.println("Enter " + numberCount + " numbers");

				   answer = input.nextDouble();
				   
				   for (int i = 1; i < numberCount; ++i) {
					   answer = answer / input.nextDouble();
					   
				   }
				   System.out.println("Result: " + answer);
			   }
			   else { 
				   System.out.println("Invalid operator");
			   }
		}
		
			
			// Scientific Mode
			
			else if (mode.equalsIgnoreCase("Scientific")) {
				System.out.print("The calculator will operate in scientific mode.");
				System.out.println();
				
				System.out.println("Enter '+' for addition, '-' for subtractions, '*' " + "for multiplication, '/' for division, 'sin' for sin x, 'cos' for cos x, 'tan' for tan x:");
				   operator = input.next();
				   
		    while(!operator.equals("+") && !operator.equals("-") && !operator.equals("*") && !operator.equals("/") && !operator.equals("sin") && !operator.equals("cos") && !operator.equals("tan")) {
					   System.out.println("Invalid mathOperator " + operator);
					   System.out.println("Enter '+' for addition, '-' for subtraction, '*' " + "for multiplication, '/' for division, 'sin' for sinx, 'cos' for cosx, 'tan' for tanx");
					   operator = input.next();
		        }
		    
		    if (operator.equals("+")) {
				   System.out.println("How many numbers do you want to add?");
				   numberCount = input.nextInt();
				   System.out.println("Enter " + numberCount + " numbers");

				   
				   for (int i = 1; i <= numberCount; i++) {
					   sum = sum + input.nextDouble();
					   answer = sum;
				   }
				   
				   System.out.println("result: " + answer);
				   
				}
				
				   else if (operator.equals("*")) {
				System.out.println("How many numbers do you want to multiply?");
				numberCount = input.nextInt();
				   System.out.println("Enter " + numberCount + " numbers");

			   
				for (int i = 1; i <= numberCount; i++) {
					multiply = multiply * input.nextDouble();
					answer = multiply;
					
				}
				System.out.println("Result: " + answer);
			}
				
				   else if(operator.equals("-")) {
					   System.out.println("How many numbers do you want to subtract?");
					   numberCount = input.nextInt();
					   System.out.println("Enter " + numberCount + " numbers");

					   answer = input.nextDouble();
					   
					   for (int i = 1; i < numberCount; i++) {
						   answer = answer - input.nextDouble();
						   
					   }
					   System.out.println("Result: " + answer);
				   }
				    
				   
				   else if(operator.equals("/")) {
					   System.out.println("How many numbers do you want to divide?");
					   numberCount = input.nextInt();
					   System.out.println("Enter " + numberCount + " numbers");

					   answer = input.nextDouble();
					   
					   for (int i = 1; i < numberCount; i++) {
						   answer = answer / input.nextDouble();
						   
					   }
					   System.out.println("Result: " + answer);
				   }
		    
		    // trigonometry functions
		    
				   else if (operator.equals("sin")) {
		    	answer = input.nextDouble();
		    	System.out.println("Enter a number in radians to find the sine");
		    	
		    answer = Math.sin(answer);
		    	System.out.println("Result: " + answer);
		      }
		    	// Robert Beckhusen
		    
				   else if (operator.equals("cos")) {
		    	answer = input.nextDouble();
		    	System.out.println("Enter a number in radians to find the cosine");
		    	
		    	answer = Math.cos(answer);
		    	System.out.println("Result: " + answer);
		    }
		    
		    
		    
				   else if (operator.equals("tan")) {
		    	answer = input.nextDouble();
		    	System.out.println("Enter a number in radians to find the tangent");
		    	
		    	answer = Math.tan(answer);
		    	System.out.println("Result: " + answer);
		    	
		    	
		    }
				   else {
					   System.out.println("Invalid operator");
				   }
			}
			else {
				System.out.println("Invalid mode");
			}
			
			
			
			
			
			
			
	    // ============= TURN ON OR OFF SECTION ====================================		
		 System.out.println("Do you want to start over? (Y/N)");
		 YesorNo = input.next();
		 
		 // === Validate user input
		 
		 while(!YesorNo.equals("Y") && !YesorNo.equals("N"))
		 {
			 System.out.println("Invalid input");
			 System.out.println("Y for yes or N for no");
			 YesorNo = input.next();
		
			 
		 }
		 
		 if(YesorNo.equals("N")) 
			 turnOnorOff = false;
			
		 
		// ================================ Calculator Ends ====================================	
			
  
		}while(YesorNo.equals("Y"));
		
		 System.out.println("Goodbye");
	      input.close();
	 
	}
  }

		
		
		
		
		
		
		

	
		
	

