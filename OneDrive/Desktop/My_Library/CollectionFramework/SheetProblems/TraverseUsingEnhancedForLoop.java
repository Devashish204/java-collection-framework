import java.util.*;

public class TraverseUsingEnhancedForLoop{

	public static ArrayList<String> toUpperCaseList(ArrayList<String> list){
		
		ArrayList<String> updatedList = new ArrayList<>();
		
		for(String lang : list){
			String updatedElement = lang.toUpperCase();
			updatedList.add(updatedElement);
		}
		return updatedList;
	}
	
	public static void main(String args[]){
		
		ArrayList<String> list = new ArrayList<>(List.of("java", "python", "c++"));
		
		ArrayList <String> resultList = toUpperCaseList(list);
		
		System.out.println(resultList);
	}
}