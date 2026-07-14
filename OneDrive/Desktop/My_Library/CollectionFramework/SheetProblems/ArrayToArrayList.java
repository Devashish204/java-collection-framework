import java.util.*;

public class ArrayToArrayList{
	
	public static ArrayList<Integer> createList(int[] source){
			ArrayList<Integer> newArrayList = new ArrayList<>();
			
			for(int i =0;i<source.length;i++){
					newArrayList.add(source[i]);
			}
			
			return newArrayList;
		}
		
	public static void main(String[] args){
		int[] source = {10,20,30,40};
		
		
		ArrayList<Integer> result = createList(source);
		
		
		System.out.print(result);
	}
}