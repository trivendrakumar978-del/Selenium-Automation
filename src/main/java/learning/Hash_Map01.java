
package learning;
import java.util.*;
public class Hash_Map01 {

	public static void main(String[] args) {
	String arr[]= {"A","B","A","C","D","B","A"};
	HashMap<String,Integer>map=new HashMap<>();
	for(String a:arr)
	{
	if(map.containsKey(a))
	{
		map.put(a,map.get(a)+1);
	}
	else
	{
		map.put(a, 1);
	}
	}
	
for(String a:map.keySet())
{
	System.out.println("Key:"+a+","+map.get(a)+" times");
}
	}

}
