import javax.swing.JFrame;


public class Runner { //Runner class creates new J frame and calls for graphics


	public static void main(String args[]){


		JFrame frame = new JFrame("Slot Machine");
		 
		Screen sc = new Screen(); //instantiate screen object
		frame.add(sc);
		 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
		 
	}
}	
