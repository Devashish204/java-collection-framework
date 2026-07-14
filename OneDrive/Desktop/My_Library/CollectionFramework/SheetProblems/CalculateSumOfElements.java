import java.util.*;

public class CalculateSumOfElements{

	public long sumOfList(ArrayList<Integer> list){
		long sum = 0;
		
			for(int i=0;i<list.size();i++){
			sum += list.get(i);
			}
			return sum;
		
	}
	public static void main(String args[]){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(1,2,3,4,5));
		
		CalculateSumOfElements c1 = new CalculateSumOfElements();
		
		long result = c1.sumOfList(list);
		
		System.out.println(result);
	}
}