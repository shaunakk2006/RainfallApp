/*
*RainfallApp.java
*15/04/24
*author @ S
*/
import javax.swing.JOptionPane;

public class RainfallApp{
	public static void main(String args[]){
		//declare variables
		int rainfall[][] = new int[4][7];
		int avg[] = new int[4];
		int total[] = new int[4];

		//declare and create objects
		Rainfall myR = new Rainfall();

		//input
		for(int i = 0; i < rainfall.length; i++){
			for(int j = 0; j<rainfall[i].length;j++){
				rainfall[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null,"Enter rainfall value: "));
			}
		}
		myR.setRainfall(rainfall);

		//process
		myR.compute();

		//output
		total = myR.getTotal();
		avg = myR.getAvg();

		for(int i = 0; i < 4; i++){
			JOptionPane.showMessageDialog(null, "The total rainfall for week " + (i+1) + " is "+total[i]+ "\n and the average rainfall for that week is " +avg[i]);
		}
	}
}