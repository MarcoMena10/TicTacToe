import java.util.Scanner;

public class PlayGame
	{
		
		public static void main(String[] args)

			{
					Board.prepareBoard();
				    Board.displayBoard();
				    Board.isWonGame() ;
				  //  Board.board[1][1] = "X";  //this replaces the blank with an X
				    Scanner input = new Scanner(System.in);
				    System.out.println("Select Game Mode:");
				    System.out.println("1. Hot Seat (2 Players)");
				    System.out.println("2. Play against Easy AI");
				    System.out.println("3. Play against Hard AI");
				    System.out.print("Enter choice (1, 2, or 3): ");
			        int choice = input.nextInt();
			        input.nextLine();  // consume newline

			        if (choice == 1) {
			            playGame();  // 2-player hot seat mode
			        } else if (choice == 2) {
			            playVseasyAI();  // vs Easy AI mode
			        } else if (choice == 3) {
			            playVsHardAI();  // vs Hard AI mode
			        } else {
			            System.out.println("Invalid choice. Exiting.");
			        }
			    }

			
			
		public static void prepareBoard()
		{
			
		}
		public static void displayBoard()
		{
			
		}
		public static void playGame() 
		{
			Scanner userStringInput = new Scanner(System.in);
			Scanner userInput = new Scanner(System.in);
			Scanner input = new Scanner(System.in);
			// Ask for player names
		    System.out.print("Enter name for Player 1 (X): ");
		    String player1 = input.nextLine();

		    System.out.print("Enter name for Player 2 (O): ");
		    String player2 = input.nextLine();

		    // Set initial player marker and name
		    String currentPlayer = player1;
		    //  String currentMarker = "X";
		    String symbol1 = "X";
		    String symbol2 = "O";
		    String currentMarker = symbol1;

			int movesMade = 0;
			String[] rows = {"A", "B", "C"};
			String[] cols = {"1", "2", "3"};
			boolean gameWon = false;
			while (movesMade < 9 && !gameWon)
				{
				  System.out.print(  ""+ currentPlayer + ", enter your move (e.g. A1, b2, C3): ");
	        String move = input.nextLine().toUpperCase();

	        int row = -1;
	        int col = -1;

	        // Use nested loops to find matching row and column
	        for (int i = 0; i < rows.length; i++) 
	        {
	            for (int j = 0; j < cols.length; j++) 
	            {
	                String validMove = rows[i] + cols[j];
	                if (move.equals(validMove)) 
	                {
	                    row = i;
	                    col = j;
	                }
	            }
	        }

	        // Check if input was valid
	        if (row == -1 || col == -1) 
	        {
	            System.out.println(" Invalid move. Try again.");
	           // continue;
	        }

	        // Check if the cell is already taken
	        if (!Board.board[row][col].equals(" ")) 
	        {
	            System.out.println(" That spot is already taken. Try another one.");
	           // continue;
	        }

	        // Place the player's symbol
	        Board.board[row][col] = currentMarker;
	        movesMade++;

	        // Display updated board
	        Board.displayBoard();

	        // Check for a winner
	        Board.isWonGame();
	        if (Board.gameWon) 
	        {
	            System.out.println(" Player " + currentPlayer + " wins!");
	           // break;
	        }

	        // Switch turns
	        if (currentMarker.equals(symbol1)) { currentMarker = symbol2; currentPlayer = player2; } 
	        else { currentMarker = symbol1; currentPlayer = player1; }
				}
	    

	    if (!Board.gameWon) {
	        System.out.println(" It's a draw!");
				
	    
			
		}
	}
		
		public static void playVseasyAI()
		{
			Scanner input = new Scanner(System.in);
			  System.out.print("Enter your name (X): ");
		        String player1 = input.nextLine();
		        String player2 = "Computer";

		        String currentPlayer = player1;
		        String symbol1 = "X";
		        String symbol2 = "O";
		        String currentMarker = symbol1;
		        int movesMade = 0;
		        String[] rows = {"A", "B", "C"};
		        String[] cols = {"1", "2", "3"};
		        Board.gameWon = false;

		        while (movesMade < 9 && !Board.gameWon) 
		        {
		            if (currentPlayer.equals(player1)) 
		            {
		                System.out.print(player1 + ", enter your move (e.g. A1, B2): ");
		                String move = input.nextLine().toUpperCase();

		                int row = -1;
		                int col = -1;

		                for (int i = 0; i < rows.length; i++) 
		                	{
		                    for (int j = 0; j < cols.length; j++) 
		                    	{
		                        if (move.equals(rows[i] + cols[j])) 
		                        	{
		                            row = i;
		                            col = j;
		                        	}
		                    	}
		                
		                	}
		              
		                if (row == -1 || col == -1) 
		                	{
		                	
		                    System.out.println("Invalid move. Try again.");
		                    //continue;
		                	}

		                if (!Board.board[row][col].equals(" ")) 
		                	{
		                    System.out.println("That spot is already taken. Try another one.");
		                    // continue;
		                
		                	}
		                Board.board[row][col] = currentMarker;
		                movesMade++;
		                
		                Board.displayBoard();
		             
		                
		                Board.isWonGame();
		                if(Board.gameWon)
		                {
		                	System.out.println("Player " + currentPlayer + " wins!");
		                }
		                else
		                	{
		                		System.out.println("Computer is making a move...");
		                        chooseAIMove();
		                        movesMade++;
		                        
		                        Board.displayBoard();
		                        
		                        Board.isWonGame();
		                        if(Board.gameWon)
		                        	{
		                        		System.out.println("Player " + currentPlayer + " wins!");
		                        	}
		                	
		            
		                
		            

				                currentPlayer = player1;
				                currentMarker = symbol1;
				                
				                if ( movesMade == 9) 
				                	{
				                    System.out.println("It's a draw!");
				                	}
		                	}
		            }
		        }
		}
		
		public static void playVsHardAI()
		{
		
			Scanner input = new Scanner(System.in);
			  System.out.print("Enter your name (X): ");
		        String player1 = input.nextLine();
		        String player2 = "Computer";

		        String currentPlayer = player1;
		        String symbol1 = "X";
		        String symbol2 = "O";
		        String currentMarker = symbol1;
		        int movesMade = 0;
		        String[] rows = {"A", "B", "C"};
		        String[] cols = {"1", "2", "3"};
		        Board.gameWon = false;

		        while (movesMade < 9 && !Board.gameWon) 
		        {
		            if (currentPlayer.equals(player1)) 
		            {
		                System.out.print(player1 + ", enter your move (e.g. A1, B2): ");
		                String move = input.nextLine().toUpperCase();

		                int row = -1;
		                int col = -1;

		                for (int i = 0; i < rows.length; i++) 
		                	{
		                    for (int j = 0; j < cols.length; j++) 
		                    	{
		                        if (move.equals(rows[i] + cols[j])) 
		                        	{
		                            row = i;
		                            col = j;
		                        	}
		                    	}
		                
		                	}
		                if (row == -1 || col == -1) 
		                	{
		                    System.out.println("Invalid move. Try again.");
		                    
		                	}
		                if (!Board.board[row][col].equals(" ")) 
		                	{
		                    System.out.println("That spot is already taken. Try another one.");
		                    continue;
		                	}

		                Board.board[row][col] = currentMarker;
		                movesMade++;

		                Board.displayBoard();
		                Board.isWonGame();

		                if (Board.gameWon) 
		                {
		                    System.out.println("Player " + currentPlayer + " wins!");
		                    
		                

		                currentPlayer = player2;
		                currentMarker = symbol2;
		                }
		                else
		                	{
		                		 System.out.println("Computer is making a move...");
		                         chooseSmartAIMove();  // <-- smart AI here
		                         movesMade++;
		                         
		                         Board.displayBoard();
		                         Board.isWonGame();
		                         
		                         if (Board.gameWon) 
		                        	 {
		                             System.out.println("Computer wins!");
		                        	 
		                             currentPlayer = player1;
		                             currentMarker = symbol1;
		                        	 }
		                         
		                             
		                	}
		                if ( movesMade == 9) 
		                	{
		                    System.out.println("It's a draw!");
		                	}
		            }
		        }
		        
		            
			
			
		}
		public static void chooseAIMove()
		{
			//generate random numbers
			int randomRow = (int) (Math.random() * 3);
		    int randomCol = (int) (Math.random() * 3);
		    if (Board.board[randomRow][randomCol].equals(" ")) 
		    	{
		        Board.board[randomRow][randomCol] = "O";
		    	}
			else
				{
					chooseAIMove();
				}
		}

		public static void chooseSmartAIMove()
		{
			   int[][] values = new int[3][3];

			    // Build a numerical board
			    for (int i = 0; i < 3; i++) 
			    {
			        for (int j = 0; j < 3; j++) 
			        {
			            if (Board.board[i][j].equals("X")) values[i][j] = 5;
			            else if (Board.board[i][j].equals("O")) values[i][j] = 2;
			            else values[i][j] = 0;
			        }
			    }
			    int [][][] lines = 
			    			{
			    						//rows					
			    						{ {0, 0}, {0, 1}, {0, 2} },
			    				        { {1, 0}, {1, 1}, {1, 2} },
			    				        { {2, 0}, {2, 1}, {2, 2} },
			    				        // Columns
			    				        { {0, 0}, {1, 0}, {2, 0} },
			    				        { {0, 1}, {1, 1}, {2, 1} },
			    				        { {0, 2}, {1, 2}, {2, 2} },
			    				        // Diagonals
			    				        { {0, 0}, {1, 1}, {2, 2} },
			    				        { {0, 2}, {1, 1}, {2, 0} }
			    			};	
			    for (int[][] line : lines) {
			        int sum = 0;
			        int emptyRow = -1;
			        int emptyCol = -1;

			        for (int[] cell : line) {
			            sum += values[cell[0]][cell[1]];
			            if (Board.board[cell[0]][cell[1]].equals(" ")) {
			                emptyRow = cell[0];
			                emptyCol = cell[1];
			            }
			        }
			        if(sum == 4 && emptyRow != -1) 
			        	{
			        		Board.board[emptyRow][emptyCol] = "O"; //win code
			        	 return;
			        	}
			        }
			    for (int[][] line : lines) 
			    	{
			        int sum = 0;
			        int emptyRow = -1;
			        int emptyCol = -1;

			        for (int[] cell : line) 
			        {
			            sum += values[cell[0]][cell[1]];
			            if (Board.board[cell[0]][cell[1]].equals(" ")) 
			            {
			                emptyRow = cell[0];
			                emptyCol = cell[1];
			            }
			        }
			        if (sum == 10 && emptyRow != -1) 
			        	{
			        		Board.board[emptyRow][emptyCol] = "O";  // block code
			                return;
			        	}
			    	}
			    if (Board.board[1][1].equals(" ")) 
			    {
			        Board.board[1][1] = "O";
			        return; // this takes center cell if free
			    }
			    // 4. Take any corner
			    int[][] corners = { {0,0}, {0,2}, {2,0}, {2,2} };
			    for (int[] c : corners) 
			    	{
			        if (Board.board[c[0]][c[1]].equals(" ")) 
			        	{
			            Board.board[c[0]][c[1]] = "O";
			            return;
			        	}
			    	}
			    // if none of this works, fallback to random move selection.
			    chooseAIMove();
		}
	}
		
		
	



