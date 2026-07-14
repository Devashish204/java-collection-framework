import java.util.*;

public class UpdateElementAtGivenIndex{

	public int updateElement(ArrayList<Integer> list, int index, int newValue){
		
		int oldValue = list.set(index,newValue);
		
		return oldValue;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(1,2,3,4));
		
		int index = 1;
		int newValue = 99;
		
		UpdateElementAtGivenIndex ul = new UpdateElementAtGivenIndex();
		
		int result = ul.updateElement(list,index,newValue);
		
		System.out.println(result);
		System.out.println(list);
			
	}
}