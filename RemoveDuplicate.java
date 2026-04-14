import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicate 
{

    public static void main(String[] args) 
    {
        
         ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(98,23,43,65,23,76,43,21,98,76,28,65,96,35,74,28)
         );

         System.out.println(list);
         //Remove Duplicate Element
         HashSet<Integer> set = new HashSet<>();

         //Add all element list to set
         set.addAll(list);

         System.out.println(set);
    }
}
