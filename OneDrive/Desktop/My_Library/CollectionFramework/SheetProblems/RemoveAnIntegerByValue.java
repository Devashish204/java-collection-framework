import java.util.*;

public class RemoveAnIntegerByValue{

	public static ArrayList<Integer> removeByValue(ArrayList<Integer> list, int value){
		
		try{
			list.remove(Integer.valueOf(value));
		}catch(IndexOutOfBoundsException e){}
		
		return list;
	}
	public static void main(String[] args){
		
		ArrayList<Integer> list = new ArrayList<>(List.of(1,1,2,3));
		
		int value = 1;
		
		ArrayList<Integer> result = removeByValue(list, value);
		
		System.out.print(result);
	}
}