import java.util.*;

public class SearchElement{
	
	public boolean findTarget(ArrayList<Integer> list, int target){
		boolean output = false;
		
		for(int i =0;i<list.size();i++){
			if(list.get(i) == target){
				output = true;
				break;
			}
		}
		return output;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(2,4,6,8));
		
		int target = 6	;
		
		SearchElement s1 = new SearchElement();
		
		boolean result = s1.findTarget(list,target);
		
		System.out.println(result);
	
	}
}