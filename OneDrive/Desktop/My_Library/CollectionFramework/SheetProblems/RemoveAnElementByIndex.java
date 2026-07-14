import java.util.*;

public class RemoveAnElementByIndex{

	public ArrayList<Integer> removeByIndex(ArrayList<Integer> list, int index){
		
		try{
			list.remove(index);
		}catch(IndexOutOfBoundsException e){
			
		}
		
		return list;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(10,20,30,40));
		
		int index = 2;
		
		RemoveAnElementByIndex r1 = new RemoveAnElementByIndex();
		
		ArrayList<Integer> result = r1.removeByIndex(list,index);
		
		System.out.println(result);
	}
}