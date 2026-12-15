import java.util.*;

public class DuplicateNumbers {


    public static List<Integer> findDuplicate(int[] numbers){
        List<Integer> duplicate = new ArrayList<>();
        Arrays.sort(numbers);
        for(int i =1;i<numbers.length;i++){
            if((numbers[i] == numbers[i-1]) && (i==1 || numbers[i] != numbers[i-2])){
                duplicate.add(numbers[i]);
            }
        }

        return duplicate;
    }

    public static void main(String [] args){
        int[] numbers = {1, 1, 2, 2, 5};
        List<Integer> ans = findDuplicate(numbers);
        System.out.println(ans);
        ans = findDuplicateUsingMap(numbers);
        System.out.println(ans);

    }

    public static List<Integer> findDuplicateUsingMap(int[]numbers){
        List<Integer> duplicate = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            map.put(numbers[i],map.getOrDefault(numbers[i],0)+1);

        }
        for(int i:map.keySet()){
            int n = map.get(i);
            if(n>1){
                duplicate.add(i);
            }

        }

        return duplicate;

    }
}
