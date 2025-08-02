package array2D;

import java.util.Arrays;

public class EmployeeTCL {

	String[] empName = {"Scott","Smith","Blake","Jayash"};
	String[][] roll = new String[10][];
	
	int savePointIndex = 0;
	
	public boolean removeEmp(String name)
	{
		int i;
		for (i = 0; i < empName.length; i++) {
			if (empName[i].equalsIgnoreCase(name)) {
				break;
			}
		}
		if (i<empName.length) {
			String[] temp = new String[empName.length-1];
			
			for(int j = 0 ; j < empName.length ; j++)
			{
				if (j<i) {
					temp[j] = empName[j];
				} else if (j>i) {
					temp[j-1] = empName[j];
				} 
			}
			
		    roll[savePointIndex] = empName;
			savePointIndex++;
			empName = temp;
			System.out.println(name+" Is Removed !");
			return true;
		} else {
			System.out.println("Employee Is Not Found!");
			return false;
		}
	}
	public boolean addEmp(String name)
	{
		String[] temp = new String[empName.length+1];
		int i;
		for (i = 0; i < empName.length; i++) {
			temp[i] = empName[i];
		}
		temp[i] = name;
		System.out.println(name+" Emplyoee Added!");
		roll[savePointIndex] = empName;
		savePointIndex++;
		empName = temp;
		return true;
	}
	public boolean commit()
	{
		Arrays.fill(empName, null);
		savePointIndex = 0;
		return true;
	}
	public boolean rollBack(int steps)
	{
		if (steps>0 && steps<=10) {
			if (savePointIndex!=0) {
				empName = roll[savePointIndex-steps];
				System.out.println("RollBacked By "+steps+" Steps");
				return true;
			}
			else {
				System.out.println("No Save Points Available");
				return false;
			}
		}
		else {
			System.out.println("Invalid RollBack Count !");
			return false;
		}
	}
	public void showEmp()
	{
		System.out.println(Arrays.toString(empName));
	}
}
