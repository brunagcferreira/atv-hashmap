import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Integer> a = new ArrayList<>(Arrays.asList(
        1, 1, 1, 3, 4, 66, 78, 99, 99, 33, 33, 666, 666, 666, 
        1, 1, 34, 56, 78, 78, 3, 3, 3, 3, 3, 3, 3, 3, 0));

        int x = numeroQueMaisSeRepete(a);

        System.out.println(x);

    }

     public static int numeroQueMaisSeRepete (ArrayList<Integer> array){

            HashMap<Integer, Integer> map = new HashMap<>();

            for (int num : array){
                
                if( !map.containsKey(num)){
                    map.put(num, 1);
                }else{
                    map.put(num, map.get(num)+1);
                }
            }

            int max = Collections.max(map.values());

            int ValorQueMaisSeRepete = 0;

            Set<Integer> set = map.keySet();


            for (Integer key : set){
                if (map.get(key) == max){
                    ValorQueMaisSeRepete = key;
                }
            }

            return ValorQueMaisSeRepete;

        }

}
