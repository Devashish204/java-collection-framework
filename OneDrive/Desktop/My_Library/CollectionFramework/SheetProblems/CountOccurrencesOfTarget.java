import java.util.*;

public class CountOccurrencesOfTarget{

	public static int countOccurrence(ArrayList<Integer> list, int target){
		
		int count = 0;
		
		for(int element: list){
				if(element == target){
				count++;
				}
		}
		
		return count;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(4, 2, 4, 4, 6, 4));
		
		int target = 4;
		
		System.out.println(countOccurrence(list,target));
	}
}