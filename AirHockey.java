import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class AirHockey {

    //Array of objects (increases with each round)
    private Puck[] pucks;
    private int roundNum;
     
    //Instace variables. Game is either start, playing or end
    private String gameState;
    private Font titleFont, textFont, promptFont;
    private Color bgColor;

    //Always start the game upon calling AirHockey
    public AirHockey() {
        //Starts at the start screen
        gameState = "start";

        //Initialize puck with 3 slots and assign 
        pucks = new Puck[3];
        for(int i = 0; i<pucks.length; i++ ){
            pucks[i] = new Puck()
        }


        //Initialize reused fonts and colors
        titleFont = new Font("Arial", Font.BOLD, 58);
        textFont = new Font("Arial", Font.PLAIN, 22);
        promptFont = new Font("Arial", Font.BOLD, 26);
        bgColor = new Color(15, 30, 60); // Dark navy blue
    }
    //Draw the different scenes depending on gameState
    public void draw(Graphics g){
        //Start screen if gameState is start
        if(gameState.equalsIgnoreCase("start")){
            drawScreen(g);
        }
        else if (gameState.equalsIgnoreCase("playing")){

        }
        else if (gameState.equalsIgnoreCase("end")){

        }
    }
    //Drawing the start screen
    public void drawScreen(Graphics g){
        //Background
        g.setColor(bgColor);
        g.fillRect(0, 0, 1000, 600); //Screen is 1000 x 600

        //Border
        g.setColor(Color.WHITE);
        g.drawRect(60, 45, 880, 510);

        //Center line and circle
        g.setColor(new Color(80, 120, 180));
        g.drawLine(500, 45, 500, 555);
        g.setColor(new Color(200, 40, 40));
        g.drawOval(430, 230, 140, 140);

        //Goals
        g.setColor(Color.WHITE);
        g.drawRect(60, 215, 30, 160);
        g.drawRect(910, 215, 30, 160);

        //Game title
        g.setColor(Color.CYAN);
        g.setFont(titleFont);
        g.drawString("AIR HOCKEY", 325, 135);

        //Game rules explanation text
        g.setColor(Color.WHITE);
        g.setFont(textFont);
        g.drawString("Player 1 (Left): W, A, S, D", 365, 230);
        g.drawString("Player 2 (Right): Arrow Keys", 360, 270);
        g.drawString("Score 4 goals to win a round.", 355, 330);
        g.drawString("First player to win 2 out of 3 rounds wins!", 295, 370);

        //Start notification
        g.setColor(Color.YELLOW);
        g.setFont(promptFont);
        g.drawString("Press ENTER to Start", 365, 485);
        
    }
}