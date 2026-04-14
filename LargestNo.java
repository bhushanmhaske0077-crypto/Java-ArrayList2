import java.util.ArrayList;
import java.util.Arrays;

public class LargestNo 
{
    

    public static void main(String[] args) 
    {
        
        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(21,43,65,32,87,31)
        );

        System.out.println(list);
        //Sort by Arraylist
        list.sort(null);
         
        System.out.println(list);
        //Largest Number
        System.out.println("Largest Number : "+(list.get(list.size()-1)));
        //Second Largest Number
        System.out.println("Second Largest Number :"+(list.get(list.size()-2)));
    }
}
