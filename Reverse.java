import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Reverse 
{
    public static void main(String[] args) 
    {
        
        ArrayList<Integer> list = new ArrayList<>(
        Arrays.asList(65,76,34,32,76)
        );
        System.out.println(list);

        Collections.reverse(list);

        System.out.println(list);
    }
}
