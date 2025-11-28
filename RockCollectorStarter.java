package HMW2;

//This is the class for this program RockCollectorStarter
public class RockCollectorStarter {
	//This is the main where everything which takes input and outputs to the console
	//No change made here
    public static void main(String[] args) {
        /*
          Do NOT make any changes to main(). This is simply
          used for testing. All of your high=level logic goes into
          simulateQuest()
         */
        int rocksCollected = 0 ;

        String commands[] ={
                "Move 3",
                "Turn Right",
                "Move 5",
                "Turn Left",
                "Move 1",
                "Turn Right",
                "Move 2",
                "Turn Right",
                "Move 10",
                "Turn Right"
        };

        String forbiddenLocs[] = {"1,1","4,1","3,3"};
        rocksCollected = simulateQuest(commands,forbiddenLocs);
        System.out.println("Total Rocks Collected: "+rocksCollected );

    }

    //This is the class where the whole quest gets simulated
    public static int simulateQuest(String[] commands, String[] forbiddenLocs) {
        /*
        This is the main simulation method that will process each command and invoke other methods.
        The main idea is as follows
            1. Iterate over the commands array
            2. If the command is a turn command, invoke turnLeft or turnRight
            3. Otherwise, if the command is a move command
                    a. Compute what the expected location would be (if there were no obstacles) - invoke getExpectedLocation
                    b. Compute what the actual location is after executing the move - invoke getActualLocation
                    c. Update startX and startY to this new location
                    d. If the expected and actual locations match increment the number of rocks collected
            4. After every command, output a line to the console indicating the current position and direction of Starlord
            5. Finally return the number of rocks collected after all commands have been executed
            **Use the getIntegerFromString method whenever you are dealing with the forbiddenLocation array to
            convert the string locations into integer coordinates.
        Inputs:
            commands - A string array containing instructions ( see assignment description for format)
            forbiddenLocs -  A string array containing the forbiddenLocations (see assignment description for format)

        Outputs:
            The position of Starlord after each command is executed

        Returns:
            The total number of rocks collected after executing all instructions
         */
    	//These are the original local variables which had the direction set to North, and the starting X and Y axis set to 0,
    	//so is the amount of rocks collected
        String dir = "North";
        int startX = 0;
        int startY = 0;
        int rocksCollected = 0;
        
        //These are the locals variables I have created
        //Will be saving the index of the first space character in this variable
        int spaceIndex; 
        //Will be saving the first word or character in this variable (before spaceIndex)
        String firstWord;
        //Will be saving the second word or character in this variable (after spaceIndex)
        String secWord;
        
        //To start the quest, I first create a for loop using the string array commands
        //This ensures that the quest runs until loop reaches the last element of the array
        for (int i = 0; i < commands.length; i++) {
        	//Finds the index of the first space character in the current command string  
        	//---I had help of AI in figuring out how to find the index and substring in an array---
        	spaceIndex = commands[i].indexOf(" ");
        	//Finds the first word up until the space
        	firstWord = commands[i].substring(0, spaceIndex);
        	//Finds the second word after the space
        	secWord = commands[i].substring(spaceIndex + 1);
        	//-----AI help ends here
        	
        	//Checks to see if the first character in the current command string is a Turn or Move
        	if (firstWord.equals("Turn")) {
        		//If it is Turn, then it checks if the second character is a left Turn or Right Turn
        		if (secWord.equals("Right")) {
        			//If it is a right turn, then the returned variable from the function turnRight(dir) is saved into the local
        			//variable dir
        			dir = turnRight(dir);
        			//As instructed, the position of Starlord after each command is executed as outputed
        			//This prints out the X and Y position
        			System.out.println(startX + "," + startY);
        			//This prints out the current direction
        			System.out.println("Current direction: " + dir);
        		}
        		//Else if the second character is a left turn, then program runs this statement
        		else if (secWord.equals("Left")) {
        			//And this time, the function turnLeft(dir) is called and saved to the local variable dir
        			dir = turnLeft(dir);
        			//Again, X and Y gets printed 
        			System.out.println(startX + "," + startY);
        			//So is the current direction
        			System.out.println("Current direction: " + dir);
        		}
        	}
        	//Else if the first character is a Move command, then the program runs this statement
        	else if (firstWord.equals("Move")) {
        		//The function getExpectedLocation() gets saved into a local variable called expectedLoc
        		String expectedLoc = getExpectedLocation(startX, startY, dir, Integer.parseInt(secWord));
        		//Similarly, the function ActualExpectedLocation() gets saved into another local variable called actualLoc
        		String actualLoc = getActualLocation(startX, startY, dir, Integer.parseInt(secWord), forbiddenLocs);
        		
        		//The string value from the variable actualLoc gets changed into an int value and saved into the 
        		//array arr
        		int[] arr = getIntegerFromString(actualLoc);
        		//The first element of the array arr gets saved into the variable startX (holds the x-axis position)
        		startX = arr[0];
        		//The second element of the array arr gets saved into the variable StartY( holds the y-axis position)
        		startY = arr[1];
        		
        		//Now, here the variable expectedLoc and actualLoc are compared to see if the Starlord was able to
        		//get to their expected location (without landing on any forbidden location)
        		if (expectedLoc.equals(actualLoc)){
        			//if yes, then variable rockCollected get incremented
        			rocksCollected++;
        		}
        		//Otherwise, not change is made and the X-axis and Y-axis gets printed
        		System.out.println(startX + "," + startY);
        		//So does the current direction
    			System.out.println("Current direction: " + dir);
        	}
        	
        }
        //After the loops ends, the the amount of rocksCollected gets returned
        return rocksCollected;
    }
    
    //This is the function where it is checked if the Starlord lands on any forbidden location using the X and Y axis
    public static boolean atForbiddenLocation(String[] forbiddenLocs, int x, int y){
        /*
        This method checks if a co-ordinate (x,y) falls on a forbidden location
        Inputs:
            forbiddenLocs -  A string array containing the forbiddenLocations (see assignment description for format)
            x,y - Two Integers that represent a point on the map eg x=1,y=3

         Returns:
            true - if (x,y) is a forbidden location, false otherwise
         */
    	//A local variable called isForbidden is created and set to false
    	boolean isForbidden = false;
    	
    	//A for loop is created and runs through the elements in the array forbiddenLocs
    	for (int i = 0; i < forbiddenLocs.length; i++) {
    		//Checks is the Starlord expected land position is a forbidden location
    		if (getStringFromInteger(x, y).equals(forbiddenLocs[i])) {
    			//If yes, then isForbidden is set to true
    			isForbidden = true;
    		}
    	}
    	//The current value of the variable isForbidden gets returned
        return isForbidden;
    }

    //This function updates the direction of the Startlord every time a left turn is made
    public static String turnLeft(String dir){
         /*
        This method returns the new direction Startlord is facing after a left turn
        Inputs:
            dir -  A string containing Starlord's current direction eg. "North"

        Returns:
            A String containing Starlord's new direction eg. "West"
         */
    	//A local variabe called currentDir is created and set to empty quotation marks
    	String currentDir = " "; 
    	
    	//Checks to see if the current direction is a North
    	if (dir.equals("North")) {
    		//If yes, then a left turn is made and the current direction gets updated to West
    		currentDir = "West";
    	}
    	//Checks to see if the current direction is a East
    	else if (dir.equals("East")) {
    		//If yes, then a left turn is made and the current direction gets updated to North
    		currentDir = "North";
    	}
    	//Checks to see if the current direction is a South
    	else if (dir.equals("South")) {
    		//If yes, then a left turn is made and the current direction gets updated to East
    		currentDir = "East";
    	}
    	//Checks to see if the current direction is a West
    	else if (dir.equals("West")) {
    		//If yes, then a left turn is made and the current direction gets updated to South
    		currentDir = "South";
    	}
    	
    	//The current value of the variable currentDir is returned
        return currentDir;
    }

    //This function updates the direction of the Starlord every time a right turn is made
    public static String turnRight(String dir){
        /*
        This method returns the new direction Startlord is facing after a right turn
        Inputs:
            dir -  A string containing Starlord's current direction eg. "North"

        Returns:
            A String containing Starlord's new direction eg. "East"
         */
    	//A local variable called currentDir is created and set to empty quotation mark
    	String currentDir = " "; 

    	//Checks if the current direction is North
    	if (dir.equals("North")) {
    		//If yes, the a right turn is made and the direction gets updated to East
    		currentDir = "East";
    	}
    	//Checks if the current direction is East
    	else if (dir.equals("East")) {
    		//If yes, the a right turn is made and the direction gets updated to South
    		currentDir = "South";
    	}
    	//Checks if the current direction is South
    	else if (dir.equals("South")) {
    		//If yes, the a right turn is made and the direction gets updated to West
    		currentDir = "West";
    	}
    	//Checks if the current direction is West
    	else if (dir.equals("West")) {
    		//If yes, the a right turn is made and the direction gets updated to North
    		currentDir = "North";
    	}
    	
    	//The current value of the variable currentDir is returned
        return currentDir;
    }

    //This function gets the expected location of the Starlord after completing the total steps
    public static String getExpectedLocation(int x,int y, String dir, int steps){
        /*
        This method returns the expected location for Starlord
        after a move command (assuming there were no forbidden locations)
        Inputs:
            x,y - Two Integers that represent Starlord' current location eg x=1,y=3
            dir -  A string containing Starlord's current direction eg. "East"
            steps - An integer containing number of steps Starlord needs to move eg. 5
      

        Returns:
            A String containing Starlord's expected location e.g. "6,3"
         */
    	//Checks to see if the current direction is North
    	if (dir.equals("North")) {
    		//if yes, move upward by increasing the Y-axis with the total number of steps
    		y += steps;
    	}
    	//Checks to see if the current direction is East
    	else if (dir.equals("East")) {
    		//if yes, move right by increasing the X-axis with the total number of steps
    		x += steps;
    	}
    	//Checks to see if the current direction is South
    	else if (dir.equals("South")) {
    		//if yes, move downward by decreasing the Y-axis with the total number of steps
    		y -= steps;
    	}
    	//Checks to see if the current direction is West
    	else if (dir.equals("West")) {
    		//if yes, move left by decreasing the X-axis with the total number of steps
    		x -= steps;
    	}
    	
    	//Returns the current X and Y-axis in string variable
        return getStringFromInteger(x, y);
    }
    
    //This function returns the actual position of the Starlord after checking for any forbidden location
	public static String getActualLocation(int x, int y, String dir, int steps, String forbiddenLocations[]){
        /*
        This method returns the actual location for Starlord
        after a single move command (taking into account forbidden locations)
        Inputs:
            x,y - Two Integers that represent Starlord' current location eg x=1,y=3
            dir -  A string containing Starlord's current direction eg. "East"
            steps - An integer containing number of steps Starlord needs to move eg. 5
            forbiddenLocs -  A string array containing the forbiddenLocations eg. [ "2,2", "4,4" ,"4,3"]


        Returns:
            A String containing Starlord's actual location e.g. "3,3" (for the above inputs)
         */
		//A local variable X is created and has the value of the origial x saved in it
		//This is done so that no change is made to original x value until it is checked that the Starlord
		//does not land on any forbidden locations
    	int X = x;
    	//This is another local variable that is created to save the value of the original y in it
    	int Y = y;
    	
    	//A for loop is created to run through each of the steps individually
    	for (int i = 0; i < steps; i++) {
    		//This checks if the current direction is North
	    	if (dir.equals("North")) {
	    		//If yes, then the local variable Y get incremented
	    		Y++;
	    		//And if that positions lands at the forbidden location
	    		if (atForbiddenLocation(forbiddenLocations, X, Y)) {
	    			//Then the loop ends
	    			break;
	    		}
	    	}
	    	//else if the current direction is East
	    	else if (dir.equals("East")) {
	    		//Then the local variable X gets incremented
	    		X++;
	    		//And again if that position lands at the forbidden location
	    		if (atForbiddenLocation(forbiddenLocations, X, Y)) {
	    			//Then the for loop ends
	    			break;
	    		}
	    	}
	    	//else if the current direction is South
	    	else if (dir.equals("South")) {
	    		//Then the local variable Y gets decremented
	    		Y--;
	    		if (atForbiddenLocation(forbiddenLocations, X, Y)) {
	    			//Then the for loop ends
	    			break;
	    		}
	    	}
	    	//else if the current direction is West
	    	else if (dir.equals("West")) {
	    		//Then the local variable X gets decremented
	    		X--;
	    		if (atForbiddenLocation(forbiddenLocations, X, Y)) {
	    			//Then the for loop ends
	    			break;
	    		}
	    	}
	    	//After each loop, the original position x get updated to the local variable X
	    	x = X;
	    	//And the original position y gets updated to the local variable Y
	    	y = Y;
	    	//By doing this at the end of each loop ensures that should XY land in a forbidden location
	    	//then the loop ends before that gets updated
	    	
    	}
    	//The updated xy value gets returned as string
		return getStringFromInteger(x, y);
    }

	//This function changes string into an integer array
    public static int[] getIntegerFromString(String location){
        /*
        This is a utility method that returns an int array
        given a location formatted as a String. For example "5,8" should return [5,8]
        Inputs:
            location - A String variable containing a pair of co-ordinates eg. "5,8"


        Returns:
            An int array containing integer versions of the x and y values at position 0 and 1 respectively
         */
    	//This line of code gets the space index with comma from the string location
    	int spaceIndex = location.indexOf(",");
    	//This variable gets the first character from the string location
    	String firstWord = location.substring(0, spaceIndex);
    	//This variable gets the second character from the string location
    	String secWord = location.substring(spaceIndex + 1);
    	//The first character gets changed into an int and gets saved into the variable X
    	int X = Integer.parseInt(firstWord);
    	//The second character similarly gets changed into an int and get saved into the variable Y
    	int Y = Integer.parseInt(secWord);
    	
    	//The value of X and Y then get saved as elements into an empty array
    	int array[] = {X, Y};
       
    	//The array then gets returned
       return array;
    }
    
    //This function changes int values to string
    public static String getStringFromInteger(int x, int y) {
    	//A local string variable X is creating, containing an empty quotation mark
    	String X = " ";
    	//A local string variable y is creating, containing an empty quotation mark
    	String Y = " ";
    	//A local string variable xy is creating, containing an empty quotation mark
    	String xy = " ";
    	
    	//The passed in x gets changed into an integer with a comma and is saved into X
    	X = Integer.toString(x) + ",";
    	//The passed in y gets changed into an integer as well (no comma) and is saved into a Y
    	Y = Integer.toString(y);
    	//The X and Y variable get concatenate together and saved into the variable xy
    	xy = X.concat(Y);
    	
    	//xy then gets returned
    	return xy;
    }

}

