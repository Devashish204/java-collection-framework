import java.util.*;
	
public class MaximumAndMinimum{
	
	public static int[] findMinMax(ArrayList<Integer> list){
		
		int[] arr = {list.get(0), list.get(0)};
		
		for(int i = 0; i<list.size();i++){
			if(list.get(i) < arr[0]){
				arr[0] = list.get(i);
			}else if(list.get(i) > arr[1]){
				arr[1] = list.get(i);
			}
		}
		
		return arr;
	}
	public static void main(String[] args){
	
		ArrayList<Integer> list = new ArrayList<>(List.of(3,7,1,9,4));
		
		int[] resultArr = findMinMax(list);
		
		System.out.println(Arrays.toString(resultArr));
		
	}
}