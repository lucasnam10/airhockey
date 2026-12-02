import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;  
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;


public class AirHockey {


       // Instance Variables
       Font fontPayout;
       Color blue, yellow, red, white, green;
       private int num1, num2, num3; //random 3 numbers
       private int winnings; //track how much a user wins after one round
       private int balance; //user balance from starting 100
       private String str = "777 = 100 points";



      // Constructor
      public SlotMachine(int balance) {
        //Example: Initialize/instantiate instance variables
        fontPayout = new Font("Arial", Font.BOLD, 20); //20 is font size. 
        blue = new Color(0, 0, 255);
        yellow = new Color(255, 255, 0);
        red = new Color(255, 0, 0);
        white = new Color(255, 255, 255);
        green = new Color(0, 128, 0);
        this.balance = balance;


      }





      /* Draw the machine (this can be just a box or you can import an image) with the 3 numbers, current balance, 
         and calls drawPayOut() */
      public void drawMachine(Graphics g) {
          // Draw the machine
            g.setColor(red);
            g.fillRect(225,220,350,160);
            g.setColor(white);
            g.setFont(new Font("Arial", Font.BOLD, 72)); 
            //drawing the 3 random numbers
            g.drawString(num1 + "", 275, 325);
            g.drawString(num2 + "", 375, 325);
            g.drawString(num3 + "", 476, 325);
        
        //draw balance 
            g.setColor(green);
            g.setFont(new Font("Arial", Font.BOLD, 20)); 
            g.drawString("balance:" + balance, 500, 40);
            g.drawString("winnings:" + winnings, 500, 80);

        //draw instructions
            g.setColor(red);
            g.setFont(new Font("Arial", Font.BOLD, 20)); 
            g.drawString("Press Space Bar to Play.", 300, 500);
        
          drawPayout(g);

        
      } 

      /* Generate 3 new random numbers for num1, num2 and num3.  Calculate the winnings.  Updates the balance and 
         winnings. */
      public void play(){
        //generating 3 random nums.
        num1 = ((int)(Math.random()*9)+1);
        num2 = ((int)(Math.random()*9)+1);
        num3 = ((int)(Math.random()*9)+1);
        balance--;
        if(num1 == num2 && num2 == num3 && num1 ==7){
            balance +=100;
            winnings = 100;
        }else if(num1 == num2 && num2 == num3 && num1 !=7){
            balance +=5;
            winnings = 5;
        }else if(num1 == num2 || num2 == num3 || num3==num1){
            balance +=2;
            winnings = 2;
        }else{
            winnings = 0;
        }   
        //if statement to tell if user won the round or not.
            if (winnings > 0){
                playwinSound();
            }else{
                playloseSound();
            }
        }

    public void playwinSound() { //method for playing sound when winning
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File("cheering.wav").getAbsoluteFile()));
            clip.start();
        } catch (Exception exc) {
            exc.printStackTrace(System.out);
        }
    }

    public void playloseSound() { //method for playing sound when loosing
        try {
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File("boing_poing.wav").getAbsoluteFile()));
            clip.start();
        } catch (Exception exc) {
            exc.printStackTrace(System.out);
        }
    }




        // Since this code is not drawing on the JPanel, I did not include a call to repaint
		
      // Return true if balance > 0. Return false otherwise.
      public boolean keepPlaying() {
        if (balance > 0){
            return true;
       }else{
        return false;
       }


    }
}

