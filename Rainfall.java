/*
*Rainfall.java
*14/04/24
*author @ S
*/
public class Rainfall{
	//declare data members
	private int rainfall[][];
	private int avg[];
	private int total[];

	//constructor
	public Rainfall(){
		rainfall = new int[4][7];
		avg = new int[4];
		total = new int[4];
	}

	//setters - one for each input
	public void setRainfall(int rainfall[][]){
		this.rainfall = rainfall;
	}

	//compute
	public void compute(){
		for(int i = 0; i < rainfall.length; i++){ //traverse each row of 2D Array
		int sum = 0; //variable to track sum, reset at start of each row
		//loop through each column in a row
			for(int j = 0; j<rainfall[i].length; j++){
				sum = sum+rainfall[i][j]; //keep running total of columns within a row
			}
			//calculate average of one row
			avg[i]=sum/7;
			//copy total for one row into total array
			total[i]=sum;
		}
	}

	//getters - one for every output
	public int[] getAvg(){
		return avg;
	}
	public int[] getTotal(){
		return total;
	}
}





