import java.util.*;

public class FindFirstLastOccurrence{
	
	public static int[] firstAndLastOccurrence(ArrayList<Integer> list, int target){
		
		int[] arr = {-1,-1};
		
		for(int i=0;i<list.size();i++){
			if(list.get(i) ==  target){
				arr[0] = i;
				break;
			}
		}
		
		if(arr[0] != -1){
		for(int i = list.size()-1; i >= arr[0]; i--){
			if(list.get(i) == target){
				arr[1] = i;
				break;
			}
		}
	}
		
		return arr;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(1,2,3));
		int target = 4;
		
		int[] result = firstAndLastOccurrence(list,target);
		
		System.out.print(Arrays.toString(result));
		
	}
}