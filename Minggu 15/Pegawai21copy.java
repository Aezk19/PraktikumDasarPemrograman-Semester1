import java.util.Scanner;

public class Pegawai21copy {

    public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		System.out.print("Input number of employees: ");
		int numberOfEmployees = sc.nextInt();
		
		int[][] hours = new int[numberOfEmployees][5];
		int[] dayTotals = new int[5];
		
		for(int e=0;e<numberOfEmployees;e++){
			System.out.print("Input name: ");
			String name = sc1.nextLine();
			int totalHours = 0;
			for(int d=0;d<5;d++){
				int h = 0;
				while(true){
					System.out.print("Working hour for day "+(d+1)+": ");
					h = sc.nextInt();
					if(h<0||h>12){
						System.out.println("Invalid input!");
					}else{
						break;
					}
				}
				hours[e][d] = h;
				totalHours = totalHours+h;
				dayTotals[d] = dayTotals[d]+h;
			}
			System.out.println("Total hours " + totalHours);
			int maxHour = findMaxHours(hours[e]);
			String status = determineOvertimeStatus(totalHours);
			System.out.println("Max hour: "+maxHour);
			System.out.println("Overtime status: "+status);
		}
		
		//print dayTotals
		for(int d=0;d<5;d++){
			System.out.println("Total work hours of day "+(d+1)+": "+dayTotals[d]);
		}
		//print highest day
		int max = dayTotals[0];
		int idxMax = 0;
		for(int i=1;i<dayTotals.length;i++){
			if(dayTotals[i]>max){
				max=dayTotals[i];
				idxMax=i;
			}
		}
		System.out.println("Max hours from all employees: "+max+", at day "+(idxMax+1));
		
    }
	
	static int findMaxHours(int[] workHours){
		int max = workHours[0];
		for(int i=1;i<workHours.length;i++){
			if(workHours[i]>max){
				max=workHours[i];
			}
		}
		return max;
	}
	
	static String determineOvertimeStatus(int totalHours){
		if(totalHours>40)
			return "OVERTIME";
		else
			return "NO OVERTIME";
	}
	
}