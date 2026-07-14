import java.util.*;

public class TraverseArrayList{
	
	public static String traverseIndexed(ArrayList<Integer> list){
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=0;i<list.size();i++){
				sb.append(list.get(i));
				if(i < list.size()-1){
				sb.append(" ");
				}
		}
		
		return sb.toString();
	}
	
	public static void main(String[] args){
	
		ArrayList<Integer> list = new ArrayList<>(List.of(4,8,15,16));
		
		String result = traverseIndexed(list);
		
		System.out.println(result);
		
	}
}