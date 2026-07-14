import java.util.*;

public class CheckWhetherTwoArrayListsAreEqual{
	
	public boolean areListsEqual(ArrayList<Integer> list1, ArrayList<Integer> list2){
		
		boolean cond = true;
		
		if(list1.size() == list2.size()){
			for(int i = 0;i<list1.size();i++){
				
				int value1 = list1.get(i);
				int value2 = list2.get(i);
				
				if(value1 != value2){
					cond = false;
					break;
				}
			}
		}else{
			cond = false;
		}
		
		return cond;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list1 = new ArrayList<>(List.of(1,2,3));
		ArrayList<Integer> list2 = new ArrayList<>(List.of(3,2,1));
		
		CheckWhetherTwoArrayListsAreEqual le = new CheckWhetherTwoArrayListsAreEqual();
		
		System.out.print(le.areListsEqual(list1,list2));
	}
}